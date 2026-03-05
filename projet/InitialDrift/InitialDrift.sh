#!/bin/bash

# 1. On se place dynamiquement à la racine (borne_arcade_code)
# On remonte de deux niveaux depuis projet/InitialDrift/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation de la piste pour InitialDrift..."

# On crée les dossiers à la racine pour MG2D
# Note : MG2D cherche souvent à la racine du projet lancé
mkdir -p decor img sounds

# On copie les ressources de manière forcée (-f) pour écraser les restes des autres jeux
cp -rf projet/InitialDrift/decor/* decor/ 2>/dev/null
cp -rf projet/InitialDrift/img/* img/ 2>/dev/null
cp -rf projet/InitialDrift/sounds/* sounds/ 2>/dev/null

echo "[INFO] Compilation du moteur de course..."
# On inclut la racine (.) et le dossier commun pour tes outils partagés
javac -cp ".:lib/*:commun" projet/InitialDrift/*.java

echo "[INFO] 🏎️ Vroum Vroum ! Départ imminent !"
# Lancement avec le nom complet du package
java -cp ".:lib/*:commun" projet.InitialDrift.Main_InitialDrift

# 🏁 Nettoyage post-course (Recommandé pour InitialDrift)
# Comme le dossier 'decor' est assez spécifique à ce jeu, 
# on le nettoie pour que les autres jeux ne s'y perdent pas.
rm -rf decor