import pygame
import random
import os
import time

# --- CONFIGURATION BORNES ---
os.environ['PYGAME_DETECT_AVX2'] = '1' 
pygame.init()

LARGEUR, HAUTEUR = 800, 600
ecran = pygame.display.set_mode((LARGEUR, HAUTEUR))
pygame.display.set_caption("Space Survival - Pro Edition")
clock = pygame.time.Clock()

# --- MAPPING TOUCHES ---
K_J1_X = pygame.K_r  # Tir
K_J1_Z = pygame.K_y  # Quitter

# --- ASSETS ---
try:
    vaisseau_img = pygame.image.load("assets/img/joueur.png").convert_alpha()
    vaisseau_img = pygame.transform.rotate(vaisseau_img, 90)
    vaisseau_img = pygame.transform.scale(vaisseau_img, (50, 50))
except:
    vaisseau_img = pygame.Surface((50, 50))
    vaisseau_img.fill((0, 255, 255))

def jouer():
    vaisseau_rect = vaisseau_img.get_rect(center=(LARGEUR//2, HAUTEUR - 60))
    projectiles, ennemis, gros_blocs = [], [], []
    bonus_violets, bonus_bleus = [], []
    
    points_destruction = 0
    temps_debut = time.time()
    dernier_violet_spawn = 0
    dernier_palier_50s = 0
    nb_ennemis_simultanes = 1
    
    temps_fin_invincibilite = 0

    running = True
    while running:
        ecran.fill((0, 0, 20))
        maintenant = time.time()
        secondes_survie = int(maintenant - temps_debut)
        
        # --- GESTION IMMORTALITÉ ---
        est_invincible = maintenant < temps_fin_invincibilite
        temps_restant_inv = max(0, temps_fin_invincibilite - maintenant)
        
        # --- APPARITION CUBE VIOLET TOUTES LES 10S ---
        if secondes_survie > 0 and secondes_survie % 10 == 0 and secondes_survie != dernier_violet_spawn:
            bonus_violets.append(pygame.Rect(random.randint(50, LARGEUR-50), -20, 25, 25))
            dernier_violet_spawn = secondes_survie

        # Difficulté progressive
        if secondes_survie // 50 > dernier_palier_50s:
            dernier_palier_50s = secondes_survie // 50
            nb_ennemis_simultanes = min(nb_ennemis_simultanes + 2, 8)

        vitesse_ennemis = 5 + min(secondes_survie // 25, 6)

        for event in pygame.event.get():
            if event.type == pygame.QUIT: running = False
            if event.type == pygame.KEYDOWN:
                if event.key == K_J1_X:
                    projectiles.append(pygame.Rect(vaisseau_rect.centerx - 2, vaisseau_rect.top, 4, 10))
                if event.key == K_J1_Z: running = False

        # Contrôles
        touches = pygame.key.get_pressed()
        if touches[pygame.K_LEFT] and vaisseau_rect.left > 0: vaisseau_rect.x -= 8
        if touches[pygame.K_RIGHT] and vaisseau_rect.right < LARGEUR: vaisseau_rect.x += 8

        # --- LOGIQUE OBJETS ---
        if random.randint(1, 40) == 1:
            for _ in range(random.randint(1, nb_ennemis_simultanes)):
                ennemis.append(pygame.Rect(random.randint(0, LARGEUR-30), random.randint(-100, -30), 30, 30))
        
        if random.randint(1, 100) == 1:
            gros_blocs.append(pygame.Rect(random.randint(0, LARGEUR-120), -60, 120, 60))

        # Collision projectiles / Blocs verts
        for g in gros_blocs[:]:
            g.y += 3
            pygame.draw.rect(ecran, (40, 200, 40), g)
            if g.colliderect(vaisseau_rect) and not est_invincible: running = False
            for p in projectiles[:]:
                if g.colliderect(p):
                    if random.randint(1, 8) == 1: # Un peu plus de chance pour le bleu
                        bonus_bleus.append(pygame.Rect(g.centerx, g.centery, 20, 20))
                    if g in gros_blocs: gros_blocs.remove(g)
                    projectiles.remove(p)
                    points_destruction += 1
                    break
            if g.top > HAUTEUR: gros_blocs.remove(g)

        # Rouges
        for e in ennemis[:]:
            e.y += vitesse_ennemis
            pygame.draw.rect(ecran, (220, 20, 20), e)
            if e.colliderect(vaisseau_rect) and not est_invincible: running = False
            if e.top > HAUTEUR: ennemis.remove(e)

        # Violets (+10 pts)
        for v in bonus_violets[:]:
            v.y += 4
            pygame.draw.rect(ecran, (148, 0, 211), v)
            if v.colliderect(vaisseau_rect):
                points_destruction += 10
                bonus_violets.remove(v)
            elif v.top > HAUTEUR: bonus_violets.remove(v)

        # Bleus (Immortel)
        for b in bonus_bleus[:]:
            b.y += 4
            pygame.draw.rect(ecran, (0, 191, 255), b)
            if b.colliderect(vaisseau_rect):
                temps_fin_invincibilite = maintenant + 6 # 6 secondes
                bonus_bleus.remove(b)
            elif b.top > HAUTEUR: bonus_bleus.remove(b)

        # --- RENDU VAISSEAU & ALERTE ---
        if est_invincible:
            # Effet clignotant si reste moins de 2 secondes
            if temps_restant_inv > 2 or int(maintenant * 10) % 2 == 0:
                pygame.draw.circle(ecran, (0, 191, 255), vaisseau_rect.center, 38, 3)
        
        ecran.blit(vaisseau_img, vaisseau_rect)

        # --- HUD ---
        font = pygame.font.SysFont("Monospace", 22, bold=True)
        txt_score = font.render(f"SCORE: {secondes_survie + points_destruction}", True, (255, 255, 0))
        ecran.blit(txt_score, (15, 15))
        
        if est_invincible:
            couleur_alerte = (0, 191, 255) if temps_restant_inv > 2 else (255, 50, 50)
            txt_inv = font.render(f"BOUCLIER: {temps_restant_inv:.1f}s", True, couleur_alerte)
            ecran.blit(txt_inv, (LARGEUR // 2 - 80, 15))

        for p in projectiles[:]:
            p.y -= 12
            if p.bottom < 0: projectiles.remove(p)
            else: pygame.draw.rect(ecran, (255, 255, 0), p)

        pygame.display.flip()
        clock.tick(60)

    pygame.quit()

if __name__ == "__main__":
    jouer()