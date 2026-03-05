#!/bin/bash

# 1. On se place dynamiquement à la racine du projet (borne_arcade_code)
# On remonte de deux niveaux depuis projet/JavaSpace/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Synchronisation des ressources de combat..."

# On prépare les dossiers à la racine pour que MG2D les trouve
mkdir -p img fonts
cp -r projet/JavaSpace/img/* img/ 2>/dev/null
cp -r projet/JavaSpace/fonts/* fonts/ 2>/dev/null
cp projet/JavaSpace/*.ttf . 2>/dev/null

echo "[INFO] Compilation de JavaSpace..."
# On inclut le point (racine) pour trouver MG2D et le dossier commun
javac -cp ".:commun" projet/JavaSpace/*.java

echo "[INFO] Lancement de la bataille spatiale !"
# On lance avec le nom complet du package depuis la racine
java -cp ".:commun" projet.JavaSpace.Main_JavaSpace