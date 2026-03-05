package commun;

import java.awt.Font;
import MG2D.geometrie.Rectangle;
import MG2D.audio.*;
import java.io.File;
import MG2D.Couleur;

public class BoiteSelection extends Boite {
    Pointeur pointeur;
    Font font;

    public BoiteSelection(Rectangle rectangle, Pointeur pointeur) {
        super(rectangle);
        this.pointeur = pointeur;
    }

    public boolean selection(ClavierBorneArcade clavier) {
        // 1. CHARGEMENT SÉCURISÉ DE LA POLICE
        try {
            File in = new File("fonts/PrStart.ttf");
            if (in.exists()) {
                // Utilisation de la méthode statique pour charger le fichier physique
                this.font = Font.createFont(Font.TRUETYPE_FONT, in).deriveFont(26.0f);
            } else {
                // Repli sur une police système si le fichier est absent
                this.font = new Font("Arial", Font.PLAIN, 26);
            }
        } catch (Exception e) {
            this.font = new Font("Arial", Font.PLAIN, 26);
            System.out.println("[ERREUR] Police : " + e.getMessage());
        }

        // 2. CHARGEMENT SÉCURISÉ DU BRUITAGE
        // On utilise le chemin absolu car MG2D cherche sinon dans les ressources internes
        Bruitage selection = null;
        try {
            File f = new File("sounds/bip.mp3");
            if (f.exists()) {
                selection = new Bruitage(f.getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println("[DEBUG] Impossible de charger le son : " + e.getMessage());
        }

        // --- NAVIGATION VERS LE HAUT ---
        if (clavier.getJoyJ1HautTape() && (pointeur.getValue() <= Graphique.tableau.length - 1)) {
            if (Graphique.textesAffiches[pointeur.getValue()] == false) {
                Graphique.afficherTexte(pointeur.getValue());
                Graphique.textesAffiches[pointeur.getValue()] = true;
            }

            // Lecture sécurisée du son
            if (selection != null) {
                try { selection.lecture(); } catch (Exception e) {}
            }

            if (pointeur.getValue() == Graphique.tableau.length - 1) {
                pointeur.setValue(0);
                for (int i = 0; i < Graphique.tableau.length; i++) {
                    Graphique.tableau[i].getTexte().translater(0, 110 * (Graphique.tableau.length - 1));
                    Graphique.tableau[i].getTexture().translater(0, 110 * (Graphique.tableau.length - 1));
                    Graphique.tableau[i].getTexte().setPolice(font);
                    Graphique.tableau[i].getTexte().setCouleur(Couleur.BLANC);
                }
            } else {
                for (int i = 0; i < Graphique.tableau.length; i++) {
                    Graphique.tableau[i].getTexte().translater(0, -110);
                    Graphique.tableau[i].getTexture().translater(0, -110);
                    Graphique.tableau[i].getTexte().setPolice(font);
                    Graphique.tableau[i].getTexte().setCouleur(Couleur.BLANC);
                }
                pointeur.setValue(pointeur.getValue() + 1);
            }
        }

        // --- NAVIGATION VERS LE BAS ---
        if (clavier.getJoyJ1BasTape() && pointeur.getValue() >= 0) {
            if (Graphique.textesAffiches[pointeur.getValue()] == false) {
                Graphique.afficherTexte(pointeur.getValue());
                Graphique.textesAffiches[pointeur.getValue()] = true;
            }

            // Lecture sécurisée du son
            if (selection != null) {
                try { selection.lecture(); } catch (Exception e) {}
            }

            if (pointeur.getValue() == 0) {
                pointeur.setValue(Graphique.tableau.length - 1);
                for (int i = 0; i < Graphique.tableau.length; i++) {
                    Graphique.tableau[i].getTexte().translater(0, -110 * (Graphique.tableau.length - 1));
                    Graphique.tableau[i].getTexture().translater(0, -110 * (Graphique.tableau.length - 1));
                    Graphique.tableau[i].getTexte().setPolice(font);
                    Graphique.tableau[i].getTexte().setCouleur(Couleur.BLANC);
                }
            } else {
                for (int i = 0; i < Graphique.tableau.length; i++) {
                    Graphique.tableau[i].getTexte().translater(0, 110);
                    Graphique.tableau[i].getTexture().translater(0, 110);
                    Graphique.tableau[i].getTexte().setPolice(font);
                    Graphique.tableau[i].getTexte().setCouleur(Couleur.BLANC);
                }
                pointeur.setValue(pointeur.getValue() - 1);
            }
        }

        if (clavier.getBoutonJ1ZTape()) {
            return false;
        }
        return true;
    }

    public Pointeur getPointeur() {
        return pointeur;
    }

    public void setPointeur(Pointeur pointeur) {
        this.pointeur = pointeur;
    }
}