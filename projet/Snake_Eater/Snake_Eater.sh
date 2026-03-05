#!/bin/bash
# On se place à la racine du projet
cd borne_arcade_code || exit 1

echo "[INFO] Préparation de Snake Eater..."
# On prépare les dossiers à la racine
mkdir -p img sounds fonts

# Copie des ressources
cp -r projet/Snake_Eater/img/* img/ 2>/dev/null
# On déplace la police là où le code la cherche
cp projet/Snake_Eater/img/PrStart.ttf fonts/ 2>/dev/null 

echo "[INFO] Compilation..."
javac -cp ".:lib/*" projet/Snake_Eater/*.java

echo "[INFO] Lancement de Snake Eater..."
java -cp ".:lib/*" projet.Snake_Eater.Snake_Eater