package commun;

import java.awt.Font;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.File;
import java.util.ArrayList;
import java.io.InputStream;
import java.io.InputStreamReader;
import MG2D.geometrie.Texture;
import MG2D.Couleur;
import MG2D.geometrie.Point;
import MG2D.geometrie.Rectangle;
import MG2D.geometrie.Texte;

public class BoiteDescription extends Boite {

    private Texte[] message;
    private boolean stop;
    private int nombreLigne;
    private Texture joystick;
    private Texture[] bouton;
    private Texte tJoystick;
    private Texte[] tBouton;
    private String[] texteBouton;
    private Texte highscore;
    private Texte[] listeHighScore;

    /* HACKED BY BENDAL */
    private Font font1 = null;
    private Font font2 = null;
    private Font font3 = null;
    private Font font4 = null;

    BoiteDescription(Rectangle rectangle) {
        super(rectangle);

        /* HACKED BY BENDAL */
        try {
            Font font = null;
            Font fontTexte = null;
            File in = new File("fonts/PrStart.ttf");
            font = Font.createFont(Font.TRUETYPE_FONT, in);
            in = new File("fonts/Volter__28Goldfish_29.ttf");
            fontTexte = Font.createFont(Font.TRUETYPE_FONT, in);
            font1 = fontTexte.deriveFont(15.0f);
            font2 = fontTexte.deriveFont(20.0f);
            font3 = font.deriveFont(25.0f);
            font4 = font.deriveFont(14.0f);
        } catch (Exception e) {
            System.err.println("Erreur chargement polices : " + e.getMessage());
        }

        bouton = new Texture[6];
        tBouton = new Texte[6];
        texteBouton = new String[7];

        // Déclaration des textures bouton + joystick
        this.joystick = new Texture("img/joystick2.png", new Point(740, 100), 40, 40);
        for (int i = 0; i < 3; i++) {
            this.bouton[i] = new Texture("img/ibouton2.png", new Point(890 + 130 * i, 130), 40, 40);
        }
        for (int i = 3; i < 6; i++) {
            this.bouton[i] = new Texture("img/ibouton2.png", new Point(890 + 130 * (i - 3), 50), 40, 40);
        }

        // Déclaration des textes bouton + joystick
        this.tJoystick = new Texte(Couleur.NOIR, "...", font1, new Point(760, 80));
        for (int i = 0; i < 3; i++) {
            this.tBouton[i] = new Texte(Couleur.NOIR, "...", font1, new Point(910 + 130 * i, 120));
        }
        for (int i = 3; i < 6; i++) {
            this.tBouton[i] = new Texte(Couleur.NOIR, "...", font1, new Point(910 + 130 * (i - 3), 40));
        }

        stop = false;
        message = new Texte[10];
        for (int i = 0; i < message.length; i++) {
            message[i] = new Texte(Couleur.NOIR, "", font2, new Point(960, 590));
            message[i].translater(0, -i * 30);
        }
        nombreLigne = 0;

        highscore = new Texte(Couleur.NOIR, "HIGHSCORE", font3, new Point(960, 335));
        listeHighScore = new Texte[10];
        for (int i = 0; i < 5; i++) {
            listeHighScore[i] = new Texte(Couleur.NOIR, "", font4, new Point(820, 310));
            listeHighScore[i].translater(0, -i * 25);
        }
        for (int i = 5; i < 10; i++) {
            listeHighScore[i] = new Texte(Couleur.NOIR, "", font4, new Point(1100, 310));
            listeHighScore[i].translater(0, -(i - 5) * 25);
        }
    }

    /**
     * Nettoie le chemin pour obtenir le dossier du jeu si un nom de fichier image est présent
     */
    private String extraireDossier(String path) {
        if (path != null && (path.endsWith(".png") || path.endsWith(".jpg"))) {
            return path.substring(0, path.lastIndexOf("/"));
        }
        return path;
    }

    public void lireFichier(String path) {
        String dossierJeu = extraireDossier(path);
        String fichier = dossierJeu + "/description.txt";

        try {
            InputStream ips = new FileInputStream(fichier);
            InputStreamReader ipsr = new InputStreamReader(ips);
            BufferedReader br = new BufferedReader(ipsr);
            String ligne;
            nombreLigne = 0;
            stop = false;

            while ((ligne = br.readLine()) != null && !stop) {
                message[nombreLigne].setTexte(ligne);
                nombreLigne++;
                if (nombreLigne >= 10) {
                    stop = true;
                }
            }
            
            // On vide les lignes restantes si le fichier est court
            for (int i = nombreLigne; i < 10; i++) {
                message[i].setTexte("");
            }

            br.close();
        } catch (Exception e) {
            System.err.println("Erreur description : " + e.getMessage());
            // Nettoyage en cas d'erreur (fichier manquant par ex)
            for (int i = 0; i < 10; i++) message[i].setTexte("");
        }
    }

    public void lireHighScore(String path) {
        // Reset des textes par défaut
        for (int i = 0; i < 10; i++) {
            if (i == 0) listeHighScore[i].setTexte("1er - ");
            else listeHighScore[i].setTexte((i + 1) + "eme - ");
        }

        String dossierJeu = extraireDossier(path);
        String fichier = dossierJeu + "/highscore";

        File f = new File(fichier);
        if (!f.exists()) {
            for (int i = 0; i < 10; i++) listeHighScore[i].setTexte("/");
        } else {
            try {
                ArrayList<LigneHighScore> liste = HighScore.lireFichier(fichier);
                for (int i = 0; i < Math.min(liste.size(), 10); i++) {
                    if (i == 0)
                        listeHighScore[i].setTexte("1er : " + liste.get(i).getNom() + " - " + liste.get(i).getScore());
                    else
                        listeHighScore[i].setTexte((i + 1) + "eme : " + liste.get(i).getNom() + " -  " + liste.get(i).getScore());
                }
            } catch (Exception e) {
                System.err.println("Erreur HighScore : " + e.getMessage());
            }
        }
    }

    public void lireBouton(String path) {
        String dossierJeu = extraireDossier(path);
        String fichier = dossierJeu + "/bouton.txt";

        try {
            InputStream ips = new FileInputStream(fichier);
            InputStreamReader ipsr = new InputStreamReader(ips);
            BufferedReader br = new BufferedReader(ipsr);
            String ligne = br.readLine();
            if (ligne == null) {
                System.err.println("Le fichier bouton est vide pour " + dossierJeu);
            } else {
                texteBouton = ligne.split(":");
                settJoystick(texteBouton[0]);
                for (int i = 0; i < 6; i++) {
                    if (i + 1 < texteBouton.length) {
                        settBouton(texteBouton[i + 1], i);
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.err.println("Erreur Bouton.txt : " + e.getMessage());
        }
    }

    // --- Getters et Setters ---

    public Texte[] getMessage() { return message; }

    public void setMessage(String msg, int a) {
        if (a >= 0 && a < message.length) {
            this.message[a].setTexte(msg);
        }
    }

    public Texture[] getBouton() { return this.bouton; }
    public Texture getJoystick() { return this.joystick; }
    public Texte[] gettBouton() { return this.tBouton; }
    public Texte gettJoystick() { return this.tJoystick; }
    public Texte getHighscore() { return this.highscore; }
    public Texte[] getListeHighScore() { return this.listeHighScore; }

    public void settJoystick(String s) { this.tJoystick.setTexte(s); }
    public void settBouton(String s, int a) {
        if (a >= 0 && a < tBouton.length) {
            this.tBouton[a].setTexte(s);
        }
    }
}