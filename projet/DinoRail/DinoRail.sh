#!/bin/bash

# 1. On récupère le dossier du script
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR"

echo "[INFO] Préparation des assets..."
# On gère les assets à la racine (toujours utile pour MG2D)
rm -rf ../../assets
mkdir -p ../../assets
cp -r assets/* ../../assets/ 2>/dev/null

echo "[INFO] Compilation DinoRail..."
# On compile depuis le dossier actuel en pointant vers la racine pour MG2D
javac -cp ".:../../" *.java

echo "[INFO] Lancement DinoRail..."
# --- LA CORRECTION EST ICI ---
# On remonte de deux niveaux pour que Java voit le dossier "projet/DinoRail"
# et on appelle le nom complet du package.
cd ../../
java -cp ".:commun" projet.DinoRail.DinoRail