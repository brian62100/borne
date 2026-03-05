#!/bin/bash

# 1. On se place dynamiquement à la racine (borne_arcade_code)
# On remonte de deux niveaux depuis projet/Puissance_X/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation des ressources Puissance X..."

# Création des dossiers cibles pour MG2D à la racine
mkdir -p img sounds

# Copie récursive des images et des sons
# On utilise -f pour forcer l'écrasement si des vieux fichiers traînent
cp -rf projet/Puissance_X/img/* img/ 2>/dev/null
cp -rf projet/Puissance_X/sounds/* sounds/ 2>/dev/null

echo "[INFO] Compilation de Puissance X..."
# On inclut la racine (.) pour MG2D et le dossier commun
javac -cp ".:lib/*:commun" projet/Puissance_X/*.java

echo "[INFO] Lancement de Puissance X..."
# Lancement avec le nom complet du package depuis la racine
java -cp ".:lib/*:commun" projet.Puissance_X.Main_Puissance_X