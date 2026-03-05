#!/bin/bash

# 1. On se place à la racine du projet (borne_arcade_code)
# On remonte de deux niveaux depuis projet/Pong/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation du terrain de Pong..."

# Création des dossiers cibles à la racine pour MG2D
mkdir -p img sounds

# Copie des images (raquette, balle, etc.)
cp -rf projet/Pong/img/* img/ 2>/dev/null

# Copie spécifique des musiques et bruitages (bip.mp3, Tied_Up.mp3)
# On cherche partout dans le dossier du jeu pour être sûr de ne rien rater
cp -f projet/Pong/*.mp3 sounds/ 2>/dev/null
cp -rf projet/Pong/sounds/* sounds/ 2>/dev/null

echo "[INFO] Compilation de Pong..."
# On inclut la racine (.) et le dossier commun pour les boutons/clavier
javac -cp ".:lib/*:commun" projet/Pong/*.java

echo "[INFO] Lancement de Pong !"
# Lancement avec le nom complet du package
java -cp ".:lib/*:commun" projet.Pong.Main_Pong