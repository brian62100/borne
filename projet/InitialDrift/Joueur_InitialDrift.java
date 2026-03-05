package projet.InitialDrift;

import MG2D.*; // Importation MG2D
import MG2D.geometrie.*;
import MG2D.geometrie.Point;
import MG2D.geometrie.Texture;

class Joueur_InitialDrift{  //Définition de la classe
    
    
    ///////////////////////////////////// Attributs \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 
    
    Texture textJoueur;

    ///////////////////////////////////// Constructeurs \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 
    
    // Constructeur par défaut
    public Joueur_InitialDrift(){
	
	textJoueur= new Texture("./projet/InitialDrift/img/stickman.png",new Point(0,0),50,100);
    }
    
    // Constructeur par copie
    public Joueur_InitialDrift(Joueur_InitialDrift j){


	textJoueur = new Texture(j.getTextureJoueur());
	
    }
    
    // Constructeur avec texture en paramètre
    public Joueur_InitialDrift(Texture text){
	
	textJoueur = new Texture(text);
    }
    
    // Constructeur avec largeur en parametre
    public Joueur_InitialDrift(int larg){
	
	textJoueur= new Texture("./projet/InitialDrift/img/stickman.png",new Point(0,0),larg,100);
	
    }
    
    // Constructeur avec point en parametre (position)
    public Joueur_InitialDrift(Point p){
	
	textJoueur = new Texture("./projet/InitialDrift/img/stickman.png",new Point(p.getX(),p.getY()),50,100);
    }
    
    // Constructeur avec point et largeur en paramètre
    public Joueur_InitialDrift(Point p, int larg ){
	
	textJoueur = new Texture("./projet/InitialDrift/img/stickman.png",new Point(p.getX(),p.getY()),larg,100);
	
    }
    
    // Constructeur avec point, largeur et hauteur en parametre
    public Joueur_InitialDrift(Point p, int larg, int haut){
	
	textJoueur = new Texture("./projet/InitialDrift/img/stickman.png",new Point(p.getX(),p.getY()),larg,haut);
    }
    
    
    
    //////////////////////////////// Accesseurs & Mutateurs \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 
    
    
    // Texture
    
    public Texture getTextureJoueur(){
	return textJoueur;
    }
    
    public void setTextureJoueur(Texture text){
	textJoueur=text;
    }
    
    
    ///////////////////////////////////////// Méthodes \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 
    
    
    
    
    //intersection
    public boolean intersection(Ennemi_InitialDrift e){
	
	return textJoueur.getBoiteEnglobante().intersection(e.getTextureEnnemi());
        
    }
   
    
    //affichage joueur
    public void add(Fenetre f){
	
	f.ajouter(textJoueur);
    }

 
    
    
    //Equals
    public boolean equals(Joueur_InitialDrift j){
	return textJoueur == j.getTextureJoueur();
	
    }
    
    
    //toString
    public String toString(){
	return new String("Texture joueur : "+textJoueur);	
    }
    
}
