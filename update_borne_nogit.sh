#!/bin/bash

# Couleurs pour la lisibilité
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # Pas de couleur

echo -e "${YELLOW}🛠️  Lancement de la mise à jour locale (SANS GIT)...${NC}"

# 1. Vérification des permissions du script de déploiement
if [ -f "deploy.sh" ]; then
    chmod +x deploy.sh
    echo -e "${GREEN}✅ Script de déploiement détecté.${NC}"
else
    echo -e "❌ Erreur : deploy.sh est introuvable dans ce dossier."
    exit 1
fi

# 2. Lancement du déploiement
# Ce script va s'occuper du clavier, de Pygame et de la compilation Java
./deploy.sh

if [ $? -eq 0 ]; then
    echo -e "${GREEN}🚀 Mise à jour terminée avec succès !${NC}"
else
    echo -e "❌ Une erreur est survenue pendant le déploiement."
    exit 1
fi