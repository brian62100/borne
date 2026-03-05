package commun;

import MG2D.geometrie.Point;
import MG2D.geometrie.Rectangle;
import MG2D.geometrie.Texture;
// Ajoute celle-ci si elle manque
import MG2D.Couleur;

public class BoiteImage extends Boite {

    Texture image;

    // Le paramètre "cheminComplet" reçoit déjà "projet/nom/photo.png"
    BoiteImage(Rectangle rectangle, String cheminComplet) {
        super(rectangle);
        try {
            // On utilise directement le chemin sans rajouter de texte
            this.image = new Texture(cheminComplet, new Point(760, 648));
        } catch (Exception e) {
            System.err.println("\n[ERREUR] BoiteImage : Impossible de charger -> " + cheminComplet);
            // Secours : On met une image qu'on sait existante
            this.image = new Texture("img/bouton2.png", new Point(760, 648));
        }
    }

    public Texture getImage() {
        return this.image;
    }

    public void setImage(String cheminComplet) {
        try {
            // Ici aussi, on utilise le chemin tel quel
            this.image.setImg(cheminComplet);
        } catch (Exception e) {
            System.err.println("[ERREUR] setImage : Chemin invalide -> " + cheminComplet);
        }
    }
}