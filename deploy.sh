#!/bin/bash

echo "🚀 Début de l'installation logicielle..."

# --- 1. CONFIGURATION CLAVIER ---
# On s'assure que le dossier système existe et on copie
if [ -f "commun/borne" ]; then
    echo "⌨️  Mise à jour du mapping clavier..."
    sudo cp commun/borne /usr/share/X11/xkb/symbols/borne
    sudo rm -rf /var/lib/xkb/*.xkm
    setxkbmap borne
else
    echo "⚠️  Fichier 'commun/borne' introuvable, étape clavier sautée."
fi

# --- 2. DÉPENDANCES PYTHON ---
echo "🐍 Vérification de Pygame pour Space Shooter..."
pip3 install pygame --quiet --break-system-packages

# --- 3. COMPILATION JAVA ---
echo "☕ Compilation Java (Commun et Menu)..."
# Compilation du dossier commun (nécessaire pour les autres)
javac commun/*.java
# Compilation de la racine (BoiteSelection, etc.)
javac *.java

# --- 4. PERMISSIONS & SCRIPTS ---
echo "🔑 Configuration des droits d'exécution..."
chmod +x *.sh
# On s'assure que les scripts dans les sous-dossiers sont aussi OK
find . -name "*.sh" -exec chmod +x {} \;

# --- 5. NETTOYAGE ---
echo "🧹 Nettoyage des résidus..."
# On garde les .class dans commun pour que le Java fonctionne, 
# mais on peut nettoyer les anciens fichiers temporaires
find . -name "*~" -type f -delete

echo "✅ La borne est prête et à jour !"