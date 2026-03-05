#!/bin/bash

# 1. On récupère le dossier où se trouve ce script de manière dynamique
# Cela permet d'ignorer totalement si on est dans /home/brian/ ou ailleurs.
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR"

echo "[INFO] 🚀 Initialisation du système de défense spatiale..."

# 2. On vérifie que les dépendances sont là (Pygame)
# Le flag --break-system-packages est nécessaire sur Debian/WSL
pip3 install pygame --quiet --break-system-packages 2>/dev/null

# 3. On s'assure que les dossiers d'assets sont présents localement
mkdir -p assets/img assets/sound

# 4. Lancement du script python
# On lance python depuis le dossier du jeu pour que les chemins relatifs 
# dans ton code (ex: pygame.image.load('assets/img/ship.png')) fonctionnent.
python3 vaisseau_shooter.py