#!/bin/bash

# 1. On se place dynamiquement à la racine (borne_arcade_code)
# On remonte de deux niveaux depuis projet/Kowasu_Renga/
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR/../../"

echo "[INFO] Préparation du chantier pour Kowasu Renga..."

# On crée les dossiers à la racine pour MG2D
mkdir -p img sounds

# On copie les ressources (images et polices)
# -f force l'écrasement pour nettoyer les restes du Démineur ou de Pong
cp -rf projet/Kowasu_Renga/img/* img/ 2>/dev/null
cp -f projet/Kowasu_Renga/*.ttf . 2>/dev/null

echo "[INFO] Compilation de Kowasu Renga..."
# On inclut la racine (.) pour MG2D et le dossier commun
javac -cp ".:lib/*:commun" projet/Kowasu_Renga/*.java

echo "[INFO] 🧱 Destruction de briques imminente ! Lancement..."
# Lancement avec le nom complet du package
java -cp ".:lib/*:commun" projet.Kowasu_Renga.Kowasu_Renga