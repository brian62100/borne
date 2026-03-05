import os
import time
from pathlib import Path
from ollama_wrapper_iut import OllamaWrapper

# Configuration du serveur local
BASE_URL = "http://10.22.28.190:11434"
MODEL_NAME = "gemma2:latest"

def generate_full_docs():
    client = OllamaWrapper(base_url=BASE_URL)
    # On définit la racine du projet (borne_arcade_code)
    root_path = Path("./projet")
    output_file = Path("DOCUMENTATION_COMPLETE.md")

    print(f"🚀 Début de la documentation complète. Serveur : {BASE_URL}")
    
    with open(output_file, "w", encoding="utf-8") as doc_file:
        doc_file.write("# Documentation Technique Complète - Borne d'Arcade\n\n")
        doc_file.write(f"Générée le : {time.ctime()}\n\n")

        # Parcours de tous les fichiers .java et .sh dans 'projet' et ses sous-dossiers
        for path in root_path.rglob('*'):
            if path.suffix in ['.java', '.sh']:
                relative_path = path.relative_to(root_path.parent)
                print(f"📄 Analyse de : {relative_path}...")

                try:
                    with open(path, 'r', encoding='utf-8', errors='ignore') as f:
                        code_content = f.read()

                    prompt = f"""
                    Tu es un architecte logiciel expert spécialisé dans la documentation technique.
                    Analyse le code fourni ci-dessous et génère une documentation structurée en Markdown.

                    CONSIGNES DE RÉDACTION :
                    - Utilise un ton professionnel et pédagogique.
                    - Si le code est ancien ou obsolète (legacy), précise-le clairement.
                    - Sois concis : va à l'essentiel.

                    FORMAT DE SORTIE (Respecte scrupuleusement ces titres) :
                    ## 1. Analyse Technique
                    - Rôle précis du fichier.
                    - Fonctions et variables clés.
                    - Dépendances logicielles.

                    ## 2. Installation
                    - Prérequis et étapes d'installation pour ce module.

                    ## 3. Ajout d'un nouveau jeu
                    - Comment étendre ou ajouter un nouveau jeu basé sur ce modèle.

                    ## 4. Guide Utilisateur
                    - Commandes et mode d'emploi rapide.

                    ---
                    Chemin du fichier : {relative_path}
                    Contenu du code :
                    {code_content}
                    """

                    # Appel au LLM local
                    result = client.generate_text(
                        model=MODEL_NAME,
                        prompt=prompt,
                        options={"temperature": 0.2} # Basse température pour plus de précision technique
                    )

                    # Écriture immédiate dans le fichier pour ne rien perdre
                    doc_file.write(f"## Fichier : `{relative_path}`\n\n")
                    doc_file.write(f"{result.response}\n\n")
                    doc_file.write("---\n\n")
                    doc_file.flush() # Force l'écriture sur le disque

                except Exception as e:
                    print(f"⚠️ Erreur sur {relative_path} : {e}")

    print(f"✅ Travail terminé ! La documentation est disponible dans {output_file}")

if __name__ == "__main__":
    generate_full_docs()