#!/bin/bash

# 1. On récupère le dossier où se trouve ce script (.sh)
# Cela permet au script de savoir où il est, peu importe d'où on l'appelle.
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR"

echo "[INFO] 🧨 Préparation de Ball-Blast..."

# 2. On s'assure que Pygame est bien là (sécurité pour la borne)
pip3 install pygame --quiet --break-system-packages 2>/dev/null

# 3. Configuration de l'environnement Python
# On ajoute le dossier actuel (.) au chemin de recherche de Python
# pour que 'import src.quelque_chose' fonctionne parfaitement.
export PYTHONPATH="${PYTHONPATH}:${DIR}"

echo "[INFO] Lancement du module principal..."

# 4. Lancement du jeu
# Utiliser 'python3 src/__main__.py' depuis le dossier racine du jeu 
# est la méthode la plus propre pour charger les assets.
python3 src/__main__.py