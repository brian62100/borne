package commun;
import java.io.File;
import java.io.IOException;

import MG2D.geometrie.Texture;
import MG2D.geometrie.Point;


public class Pointeur {
    private int value;
    private Texture triangleGauche;
    private Texture triangleDroite;
    private Texture rectangleCentre;

    public Pointeur(){
		this.triangleGauche = new Texture("img/star.png", new Point(30, 492), 40,40);
		// this.triangleDroite = new Triangle(Couleur .ROUGE, new Point(550, 560), new Point(520, 510), new Point(550, 460), true);
		this.triangleDroite = new Texture("img/star.png", new Point(530, 492), 40,40);
		this.rectangleCentre = new Texture("img/select2.png", new Point(80, 460), 440, 100);
		this.value = Graphique.tableau.length-1;
    }

    public void lancerJeu(ClavierBorneArcade clavier){
		if(clavier.getBoutonJ1ATape()){
			try {
				Graphique.stopMusiqueFond();

				String cheminRelatif = Graphique.tableau[getValue()].getChemin(); 
				String nomJeu = Graphique.tableau[getValue()].getNom();        
				String cheminFichierSh = cheminRelatif + "/" + nomJeu + ".sh";

				System.out.println("[EXEC] Lancement Ubuntu : " + cheminFichierSh);

				// Syntaxe native Linux : on appelle "sh" directement
				ProcessBuilder pb = new ProcessBuilder("sh", cheminFichierSh);

				pb.directory(new java.io.File(".")); 
				pb.inheritIO();

				Process p = pb.start();
				// p.waitFor(); // Optionnel : bloque le menu tant que le jeu est ouvert
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}




    public int getValue() {
		return value;
    }

    public void setValue(int value) {
	this.value = value;
    }

    public Texture getTriangleGauche() {
	return triangleGauche;
    }

    public void setTriangleGauche(Texture triangleGauche) {
	this.triangleGauche = triangleGauche;
    }

    public Texture getTriangleDroite() {
	return triangleDroite;
    }

    public void setTriangleDroite(Texture triangleDroite) {
	this.triangleDroite = triangleDroite;
    }

    public Texture getRectangleCentre() {
	return rectangleCentre;
    }

    public void setRectangleCentre(Texture rectangleCentre) {
	this.rectangleCentre = rectangleCentre;
    }

}
