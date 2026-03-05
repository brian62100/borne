package projet.Kowasu_Renga;

import MG2D.*;
import MG2D.geometrie.Cercle;
import MG2D.geometrie.Point;
import MG2D.geometrie.Rectangle;
import MG2D.geometrie.Texture;
import commun.ClavierBorneArcade;
import commun.HighScore;
import MG2D.geometrie.Texte;
import java.io.File;
import java.awt.Font;

public class Kowasu_Renga {

    // --- CONFIGURATION ET CONSTANTES ---
    final static int largeur = 1280;
    final static int hauteur = 1024;
    final static int vitesseBase = 6; // Vitesse de déplacement en pixels (plus stable que le délai sleep)

    // Fenêtre de jeu
    static FenetrePleinEcran f = new FenetrePleinEcran("Kowasu Renga");

    // Éléments du joueur (Raquette)
    private static Point a = new Point((largeur / 2) - 40, 50);
    private static Point b = new Point((largeur / 2) + 40, 60);
    private static Rectangle joueur = new Rectangle(Couleur.BLANC, a, b, true);

    // Éléments de la balle
    private static Point centre = new Point(640, 80);
    private static Cercle balle = new Cercle(Couleur.BLANC, centre, 8, true);

    // Variables de mouvement
    private static double dx = 0; // Direction X
    private static double dy = 0; // Direction Y
    private static int cx = 2;    // Multiplicateur de vitesse X
    private static int cy = 5;    // Multiplicateur de vitesse Y (plus rapide en vertical pour le dynamisme)

    private static ClavierBorneArcade clavier;
    private static int nbVies = 3;

    // Fond d'écran
    private static Texture background = new Texture("img/background.jpg", new Point(0, 0), largeur, hauteur);

    public static void main(String[] args) {

        // --- INITIALISATION ---
        clavier = new ClavierBorneArcade();
        f.addKeyListener(clavier);
        f.getP().addKeyListener(clavier);

        f.ajouter(background);
        f.ajouter(joueur);
        f.ajouter(balle);

        // --- GÉNÉRATION DES BRIQUES ---
        int c = 0;   // Index couleur
        int z = 0;   // Index du bloc dans le tableau
        int nbCoupBase = 5; 

        Couleur[] couleur = {
            new Couleur(103, 11, 122),  // Violet
            new Couleur(12, 73, 156),   // Bleu foncé
            new Couleur(106, 204, 229), // Bleu clair
            new Couleur(121, 160, 5),   // Vert
            new Couleur(250, 241, 24)   // Jaune
        };

        Rectangle[] bloc = new Rectangle[75];
        int[][] info_bloc = new int[75][3]; // [0]: actif(1)/mort(0), [1]: coups restants, [2]: index couleur

        for (int i = 200; i < 450; i += 50) {
            for (int j = 40; j < 1180; j += 80) {
                bloc[z] = new Rectangle(couleur[c], new Point(j, hauteur - i - 38), 68, 38, true);
                info_bloc[z][0] = 1;
                info_bloc[z][1] = nbCoupBase;
                info_bloc[z][2] = c;
                f.ajouter(bloc[z]);
                z++;
            }
            c++;
            nbCoupBase--;
        }

        // --- INTERFACE (SCORE ET VIES) ---
        Texture[] score_nb = new Texture[5];
        for (int i = 0; i < 5; i++) {
            score_nb[i] = new Texture("img/0.png", new Point(largeur - 32 - (i * 32), hauteur - 40));
            f.ajouter(score_nb[i]);
        }

        // Chargement de la police
        Font font = null;
        try {
            font = Font.createFont(Font.TRUETYPE_FONT, new File("font.ttf")).deriveFont(20.0f);
        } catch (Exception e) {
            font = new Font("Arial", Font.BOLD, 20);
        }
        Texte viesRestantes = new Texte(Couleur.BLANC, nbVies + " balles restantes", font, new Point(120, hauteur - 40));
        f.ajouter(viesRestantes);

        int score = 0;
        int hitCounter = 0;

        // --- BOUCLE PRINCIPALE ---
        while (nbVies >= 0) {
            
            // OPTIMISATION : Sleep constant (60 FPS environ) pour éviter les lags processeur
            try { Thread.sleep(12); } catch (Exception e) {}

            // Démarrage de la balle (Bouton A)
            if (clavier.getBoutonJ1ATape() && dx == 0 && dy == 0) {
                dx = 1;
                dy = 1;
            }

            // Quitter le jeu (Bouton Z)
            if (clavier.getBoutonJ1ZTape()) { System.exit(0); }

            // --- MOUVEMENTS JOUEUR ---
            if (clavier.getJoyJ1GaucheEnfoncee() && joueur.getA().getX() > 0) {
                joueur.translater(-10, 0);
                if (dx == 0 && dy == 0) balle.translater(-10, 0); // La balle suit la raquette avant le tir
            }
            if (clavier.getJoyJ1DroiteEnfoncee() && joueur.getB().getX() < largeur) {
                joueur.translater(10, 0);
                if (dx == 0 && dy == 0) balle.translater(10, 0);
            }

            // --- PHYSIQUE DE LA BALLE ---
            // Rebond murs latéraux
            if (balle.getO().getX() - 8 <= 0 || balle.getO().getX() + 8 >= largeur) {
                dx = -dx;
            }
            // Rebond plafond
            if (balle.getO().getY() + 8 >= hauteur) {
                dy = -1;
            }

            // Perte de balle (Bas de l'écran)
			if (balle.getO().getY() <= 0) {
				dx = 0; 
				dy = 0;
				nbVies--;
				
				// Mise à jour du texte des vies
				viesRestantes.setTexte(nbVies + (nbVies > 1 ? " balles restantes" : " balle restante"));
				
				// POSITION DE DÉPART : On recalcule les points proprement
				int centreX = largeur / 2;
				int raquetteLargeurDemi = 40; // 80 de large au total

				// On utilise setA et setB mais dans un ordre qui ne crée pas d'inversion
				// OU encore mieux : on déplace directement l'objet existant
				joueur.setA(new Point(0, 50)); // On l'écarte temporairement à gauche
				joueur.setB(new Point(80, 60)); // On définit sa taille
				joueur.translater(centreX - 40, 0); // On le centre proprement

				// On remet la balle sur la raquette
				balle.setO(new Point(centreX, 80));
				
				// Si plus de vies, on termine
				if (nbVies < 0) {
					break; // Sort de la boucle while
				}
			}

            // Rebond sur Raquette
            if (balle.intersectionRapide(joueur)) {
                dy = 1;
                // Calcul de l'angle en fonction de l'endroit où on touche la raquette
                int milieuJoueur = (joueur.getB().getX() + joueur.getA().getX()) / 2;
                dx = (double)(balle.getO().getX() - milieuJoueur) / 10.0;
            }

            // --- COLLISIONS BRIQUES ---
            for (int i = 0; i < 75; i++) {
                // OPTIMISATION : On ne teste que les blocs actifs
                if (info_bloc[i][0] == 1 && balle.intersectionRapide(bloc[i])) {
                    
                    // Logique de rebond simple
                    dy = -dy; 

                    if (info_bloc[i][1] <= 1) { // Le bloc casse
                        f.supprimer(bloc[i]);
                        info_bloc[i][0] = 0;
                        score += 100;
                    } else { // Le bloc résiste
                        info_bloc[i][1]--;
                        info_bloc[i][2]++; // Change de couleur
                        bloc[i].setCouleur(couleur[info_bloc[i][2] % couleur.length]);
                        score += 10;
                    }

                    // Mise à jour visuelle du score
                    int s = score;
                    for(int y=0; y<5; y++) {
                        int mod = s % 10;
                        score_nb[y].setImg("img/" + mod + ".png");
                        s /= 10;
                    }
                    break; // Un seul impact par frame pour éviter les rebonds multiples bizarres
                }
            }

            // Appliquer le mouvement
            if (dx != 0 || dy != 0) {
                balle.translater((int)(dx * cx), (int)(dy * cy));
            }

            f.rafraichir(); // Un seul rafraîchissement à la fin
        }

        // Fin de partie
        HighScore.demanderEnregistrerNom(f, clavier, null, score, "highscore");
    }
}