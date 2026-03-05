#!/bin/bash

# 1. On se place dynamiquement à la racine (borne_arcade_code)
# On remonte de deux niveaux depuis projet/Minesweeper/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation du terrain de Minesweeper..."

# Création des dossiers cibles à la racine pour MG2D
# C'est ici que le code Java ira chercher "./img/..." et "./sounds/..."
mkdir -p img sounds

# Copie récursive et forcée des assets
# (Nettoyage des anciens fichiers pour éviter d'avoir un 'cactus' de DinoRail dans le démineur !)
cp -rf projet/Minesweeper/img/* img/ 2>/dev/null
cp -rf projet/Minesweeper/sounds/* sounds/ 2>/dev/null

echo "[INFO] Compilation du Démineur..."
# On inclut la racine (.) pour MG2D et le dossier commun
javac -cp ".:lib/*:commun" projet/Minesweeper/*.java

echo "[INFO] 💣 Attention où vous marchez ! Lancement..."
# Lancement avec le nom complet du package
java -cp ".:lib/*:commun" projet.Minesweeper.Minesweeper