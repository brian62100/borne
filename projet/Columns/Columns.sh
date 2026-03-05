#!/bin/bash

# 1. On se place dynamiquement à la racine (borne_arcade_code)
# On remonte de deux niveaux depuis projet/Columns/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation des ressources Columns..."

# On crée les dossiers de destination à la racine pour MG2D
mkdir -p img/game/gems
mkdir -p img/menu
mkdir -p sounds

# Copie récursive des images (respecte la structure interne du jeu)
cp -r projet/Columns/img/* img/ 2>/dev/null

# On gère les sons (on essaie les deux noms courants : sounds et audio)
cp -r projet/Columns/sounds/* sounds/ 2>/dev/null
cp -r projet/Columns/audio/* sounds/ 2>/dev/null

echo "[INFO] Compilation de Columns..."
# On inclut le point (racine) pour MG2D et le dossier commun
# On garde lib/* si tu as des .jar, sinon on utilise le dossier source MG2D
javac -cp ".:lib/*:commun" projet/Columns/*.java

echo "[INFO] Lancement de Columns !"
# Lancement avec le nom complet du package
java -cp ".:lib/*:commun" projet.Columns.Main_Columns