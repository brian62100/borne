// Main.java (Version Blindée)
import commun.Graphique;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        // On mémorise le dossier de départ de la borne
        String racine = System.getProperty("user.dir");
        Graphique g = new Graphique();
        
        while(true) {
            try {
                // AVANT de relancer le menu, on s'assure qu'on est au bon endroit
                System.setProperty("user.dir", racine);
                
                g.selectionJeu();
                
                if (g.getFenetre() != null) {
                    g.getFenetre().rafraichir();
                }
            } catch (Exception e) {
                System.out.println("[RECOUVREMENT] Erreur détectée, retour au menu...");
            }
            
            try { Thread.sleep(50); } catch(InterruptedException e) {}
        }
    }
}