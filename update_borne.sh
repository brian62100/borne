#!/bin/bash

# Couleurs pour la lisibilité
GREEN='\033[0;32m'
NC='\033[0m' # Pas de couleur

echo -e "${GREEN}🔄 Vérification des mises à jour sur GitHub...${NC}"

# 1. On récupère les changements
git pull origin main

# On vérifie si le git pull a réussi
if [ $? -eq 0 ]; then
    echo -e "${GREEN}✅ Code récupéré. Lancement de l'installation...${NC}"
    
    # 2. On rend le script de déploiement exécutable au cas où
    chmod +x deploy.sh
    
    # 3. On lance le déploiement
    ./deploy.sh
else
    echo "❌ Erreur lors du git pull. Vérifiez votre connexion internet."
    exit 1
fi