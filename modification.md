# Rapport de Mise à Jour - Système Borne d'Arcade
#### Ce document récapitule les dernières évolutions du projet, incluant l'automatisation de la documentation, la restructuration globale du code et l'ajout de nouveaux contenus.

## Génération de la Documentation par IA
#### Le système intègre désormais un générateur automatique de documentation basé sur l'IA.

#### État actuel : Fonctionnel. La qualité de la documentation générée est élevée, offrant une explication claire des classes et méthodes.

#### Note technique : En raison du volume de données, le processus peut parfois rencontrer des erreurs réseau ou des latences.

#### Temps d'exécution : Comptez environ 1 à 2 heures pour une génération complète.

## Commande de lancement :

    Assurez-vous d'être dans le dossier Borne_arcade_code
    
    python3 full_documentation_generator.py

## Modifications et Optimisations du Programme
### 1. Restructuration et Refactorisation
#### Pour améliorer la maintenance et la clarté du projet, les composants transversaux ont été déplacés :

#### Dossier **commun/** : Centralise désormais les classes essentielles telles que Bouton, Graphique, et la gestion du clavier (ClavierBorneArcade).

#### Mise à jour des scripts : Tous les fichiers .sh (Shell scripts) ont été réparés pour pointer vers les nouveaux chemins des packages.

#### Organisation des Imports : Le code des jeux a été mis à jour pour respecter la nouvelle hiérarchie des packages Java et Python.

### 2. Correction du Système Audio (MG2D)
### ATTENTION !
#### Problème détecté : Un bug dans la bibliothèque MG2D ajoute automatiquement un caractère / en préfixe des chemins de fichiers.
#### Conséquence : Les chemins deviennent /sons/nom_du_fichier.mp3, ce qui empêche le chargement des ressources sur la plupart des jeux. Une correction manuelle des chemins ou un patch de la bibliothèque est à prévoir.

### 3. Inversion du Mapping Clavier (Système)
#### Suite à un problème matériel, les contrôles du Joueur 1 et du Joueur 2 ont été inversés directement dans la configuration système Linux (/usr/share/X11/xkb/symbols/borne).

#### Joueur 1 : Désormais assigné aux touches A, Z, E, Q, S, D.

#### oueur 2 : Désormais assigné aux touches F, G, H, R, T, Y.

#### Cette modification est globale et impacte tous les logiciels lancés sur la borne.

## Nouveau Jeu : Space Shooter (Survival)
#### Un nouveau titre a été ajouté au catalogue de la borne : Space Shooter.

#### Concept : Un jeu de survie spatial où le joueur doit éviter des obstacles et détruire des ennemis.

#### Système de Score :

#### +1 point par seconde de survie.

#### +1 point par ennemi (cube vert) détruit.

#### +10 points pour la collecte des bonus violets.

### Mécaniques spéciales :

#### Difficulté progressive : Augmentation de la vitesse et du nombre d'ennemis toutes les 50 secondes (jusqu'à 8 ennemis simultanés).

#### Power-ups : Apparition de cubes bleus offrant une immortalité temporaire (6 secondes) avec alerte visuelle avant la fin du bouclier.

#### Contrôles : Entièrement compatible avec le nouveau mapping de la borne (Joystick 1 + Bouton de tir).