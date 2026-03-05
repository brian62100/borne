package commun;

import java.awt.Font;
import java.io.IOException;
import java.nio.file.*;
import java.io.File;

import MG2D.geometrie.*;
import MG2D.audio.*;
import MG2D.*;

public class Graphique {

    private static final FenetrePleinEcran f = new FenetrePleinEcran("_Menu Borne D'arcade_");

    private int TAILLEX;
    private int TAILLEY;
    private ClavierBorneArcade clavier;
    private BoiteSelection bs;
    private BoiteImage bi;
    private BoiteDescription bd;
    public static Bouton[] tableau;
    private Pointeur pointeur;
    Font font;
    Font fontSelect;
    public static boolean[] textesAffiches;
    public static Bruitage musiqueFond;
    private static String[] tableauMusiques;
    private static int cptMus;
    private int frame = 0;
    private boolean fermetureMenu = false;
    private int selectionSur = 0;
    // On pré-déclare les objets du menu de sortie pour ne pas les recréer sans cesse
    private Texture fondBlancTransparent = new Texture("./img/blancTransparent.png", new Point(0,0));
    private Rectangle boutonNon = new Rectangle(Couleur.ROUGE, new Point(340, 600), 200, 100, true);
    private Rectangle boutonOui = new Rectangle(Couleur.VERT, new Point(740, 600), 200, 100, true);
    private Texte messageQuitter; // On l'initialisera dans le constructeur avec la font
    private Rectangle rectSelection = new Rectangle(Couleur.BLEU, new Point(330,590), 220, 120, true);

    public Graphique() {

        TAILLEX = 1280;
        TAILLEY = 1024;
        

        /* ===== FONT ===== */
        try {
            File in = new File("fonts/PrStart.ttf");
            font = Font.createFont(Font.TRUETYPE_FONT, in).deriveFont(32.0f);
        } catch (Exception e) {
            System.err.println("Font error: " + e.getMessage());
            font = new Font("Arial", Font.BOLD, 32); // Police de secours
        }

        f.setVisible(true);
        clavier = new ClavierBorneArcade();
        f.addKeyListener(clavier);
        f.getP().addKeyListener(clavier);

        /* ===== COMPTAGE DES JEUX ===== */
        // On essaie src/projet, sinon on essaie juste projet (si on est dans bin)
        Path yourPath = Paths.get("projet");
        if(!Files.exists(yourPath)) yourPath = Paths.get("projet");
        
        int cpt = 0;
        try (DirectoryStream<Path> directoryStream = Files.newDirectoryStream(yourPath)) {
            for (Path path : directoryStream) {
                if (Files.isDirectory(path)) {
                    cpt++;
                }
            }
        } catch (Exception e) {
            System.err.println("Erreur : Dossier projet introuvable. Vérifiez l'emplacement.");
        }

        tableau = new Bouton[cpt];
        textesAffiches = new boolean[cpt];
        for (int i = 0; i < cpt; i++) {
            textesAffiches[i] = true;
        }

        Bouton.remplirBouton();
        

        pointeur = new Pointeur();
        bs = new BoiteSelection(
                new Rectangle(Couleur.GRIS_CLAIR, new Point(0, 0), new Point(640, TAILLEY), true),
                pointeur
        );

        bi = new BoiteImage(
                new Rectangle(Couleur.GRIS_FONCE, new Point(640, 512), new Point(TAILLEX, TAILLEY), true),
                tableau[pointeur.getValue()].getChemin()
        );

        bd = new BoiteDescription(
                new Rectangle(Couleur.GRIS, new Point(640, 0), new Point(TAILLEX, 512), true)
        );

        bd.lireFichier(tableau[pointeur.getValue()].getChemin());
        bd.lireHighScore(tableau[pointeur.getValue()].getChemin());

        Texture fond = new Texture("img/fondretro3.png", new Point(0, 0), TAILLEX, TAILLEY);

        f.ajouter(fond);
        f.ajouter(bi.getImage());

        for (int i = 0; i < bd.getMessage().length; i++) {
            f.ajouter(bd.getMessage()[i]);
        }

        f.ajouter(pointeur.getTriangleGauche());
        f.ajouter(pointeur.getTriangleDroite());

        for (int i = 0; i < tableau.length; i++) {
            f.ajouter(tableau[i].getTexture());
        }

        f.ajouter(pointeur.getRectangleCentre());

        for (int i = 0; i < tableau.length; i++) {
            f.ajouter(tableau[i].getTexte());
            tableau[i].getTexte().setPolice(font);
            tableau[i].getTexte().setCouleur(Couleur.BLANC);
        }

        for (int i = 0; i < bd.getBouton().length; i++) {
            f.ajouter(bd.getBouton()[i]);
        }

        f.ajouter(bd.getJoystick());

        for (int i = 0; i < bd.gettBouton().length; i++) {
            f.ajouter(bd.gettBouton()[i]);
        }

        f.ajouter(bd.gettJoystick());

        f.ajouter(new Ligne(Couleur.NOIR, new Point(670, 360), new Point(1250, 360)));
        f.ajouter(new Ligne(Couleur.NOIR, new Point(670, 190), new Point(1250, 190)));
        f.ajouter(new Ligne(Couleur.NOIR, new Point(960, 210), new Point(960, 310)));

        f.ajouter(bd.getHighscore());

        for (int i = 0; i < bd.getListeHighScore().length; i++) {
            f.ajouter(bd.getListeHighScore()[i]);
        }

        /* ===== MUSIQUE ===== */
        Path cheminMusiques = Paths.get("sounds/bg");
        cptMus = 0;

        try (DirectoryStream<Path> directoryStream = Files.newDirectoryStream(cheminMusiques)) {
            for (Path path : directoryStream) {
                cptMus++;
            }
            
            tableauMusiques = new String[cptMus];
            int j = cptMus - 1;
            for (Path path : Files.newDirectoryStream(cheminMusiques)) {
                tableauMusiques[j--] = path.getFileName().toString();
            }
            lectureMusiqueFond();

        } catch (Exception e) {
            System.out.println("[INFO] Musique non trouvée, démarrage silencieux.");
            tableauMusiques = new String[0];
            cptMus = 0;
        }

    }

    // À ajouter dans la classe Graphique
    public FenetrePleinEcran getFenetre() {
        return f;
    }

    public void selectionJeu() {
        // 1. Clignotement du texte de sélection
        if (frame == 0 && textesAffiches[pointeur.getValue()]) {
            f.supprimer(tableau[pointeur.getValue()].getTexte());
            textesAffiches[pointeur.getValue()] = false;
        } else if (frame == 3 && !textesAffiches[pointeur.getValue()]) {
            f.ajouter(tableau[pointeur.getValue()].getTexte());
            textesAffiches[pointeur.getValue()] = true;
        }
        frame = (frame >= 6) ? 0 : frame + 1;

        // 2. Logique principale
        if (!fermetureMenu) {
            if (bs.selection(clavier)) {
                String dossierJeu = tableau[pointeur.getValue()].getChemin(); // ex: "projet/CursedWare"

                // TEST 1 : Sans le src (MG2D préfère souvent ça)
                bi.setImage(dossierJeu + "/photo.png"); 
                
                // Si tes fichiers texte ne sont plus trouvés, ajoute le src JUSTE pour eux :
                bd.lireFichier(dossierJeu);
                bd.lireHighScore(dossierJeu);
                bd.lireBouton(dossierJeu);
                
                pointeur.lancerJeu(clavier);
            } else {
                // Si on demande à quitter (souvent touche Echap dans BoiteSelection)
                f.ajouter(fondBlancTransparent);
                f.ajouter(messageQuitter);
                f.ajouter(rectSelection);
                f.ajouter(boutonNon);
                f.ajouter(boutonOui);
                fermetureMenu = true;
            }
        } else {
            // Logique du menu de confirmation Quitter
            if (clavier.getJoyJ1DroiteEnfoncee()) selectionSur = 1;
            if (clavier.getJoyJ1GaucheEnfoncee()) selectionSur = 0;

            if (selectionSur == 0) {
                rectSelection.setB(new Point(550, 710));
                rectSelection.setA(new Point(330, 590));
            } else {
                rectSelection.setB(new Point(950, 710));
                rectSelection.setA(new Point(730, 590));
            }

            if (clavier.getBoutonJ1ATape()) { // Touche F
                if (selectionSur == 0) {
                    f.supprimer(fondBlancTransparent);
                    f.supprimer(messageQuitter);
                    f.supprimer(rectSelection);
                    f.supprimer(boutonNon);
                    f.supprimer(boutonOui);
                    fermetureMenu = false;
                } else {
                    System.exit(0);
                }
            }
        }
        f.rafraichir();
    }

    /* ===== 2. LECTURE MUSIQUE ===== */
    public static void lectureMusiqueFond() {
        if (cptMus > 0 && tableauMusiques != null) {
            try {
                int randomIdx = (int)(Math.random() * cptMus);
                String fichier = "sounds/bg/" + tableauMusiques[randomIdx];
                
                // On vérifie si le fichier existe vraiment avant de le charger
                File f = new File(fichier);
                if(f.exists()){
                    musiqueFond = new Bruitage(fichier);
                    musiqueFond.lecture();
                }
            } catch (Exception e) {
                System.out.println("[DEBUG] Erreur lecture audio : " + e.getMessage());
                musiqueFond = null; // Important pour éviter le crash au stop
            }
        }
    }

    /* ===== 3. STOP MUSIQUE ===== */
    public static void stopMusiqueFond() {
        // 1. On copie la référence dans une variable locale
        // Même si la variable globale devient null ailleurs, 'temp' restera l'objet
        var temp = musiqueFond; 

        try {
            if (temp != null) {
                temp.arret();
            }
        } catch (Exception e) {
            System.out.println("[DEBUG] Impossible d'arrêter la musique : " + e.getMessage());
        } finally {
            musiqueFond = null;
        }
    }

    /* ===== 4. AFFICHER TEXTE ===== */
    public static void afficherTexte(int valeur) {
        if (valeur >= 0 && valeur < tableau.length) {
            f.ajouter(tableau[valeur].getTexte());
        }
    }
}