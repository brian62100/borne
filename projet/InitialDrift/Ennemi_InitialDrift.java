package projet.InitialDrift;

import MG2D.geometrie.Point;
import MG2D.geometrie.Texture;
class Ennemi_InitialDrift{ // Définition de la classe
    
    ///////////////////////////////////// Attributs \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ 
    
    Texture textEnnemi; //Texture de l'ennemi
    int vitesse; // Vitesse de l'ennemi
    
    ///////////////////////////////////// Constructeurs \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ \
    
    // Constructeur par défaut
    public Ennemi_InitialDrift(){
	
	textEnnemi = new Texture("voiture.jpg",new Point(0,0),75,100);
	vitesse = 5;
    }
    
    // Constructeur par copie
    public Ennemi_InitialDrift(Ennemi_InitialDrift ee){
	
	textEnnemi = new Texture(ee.getTextureEnnemi());
	vitesse = ee.getVitesse();
    }
    
    
    //Constructeur avec texture en parametre
    public Ennemi_InitialDrift(java.lang.String chemin){
	textEnnemi= new Texture(chemin,new Point(0,0),75,100);
	vitesse = 5;
    }
    
    public Ennemi_InitialDrift(java.lang.String chemin, Point a){
	textEnnemi= new Texture(chemin,a,75,100);
	vitesse = 5;
    }
    
    
    // Constructeur avec vitesse en parametre
    public Ennemi_InitialDrift(int vit){
	
	textEnnemi = new Texture("voiture.jpg",new Point(0,0),75,100);
	vitesse = vit;
    }
    
    // Constructeur avec une position en parametre
    public Ennemi_InitialDrift(Point aa){
	textEnnemi = new Texture("voiture.jpg",new Point(aa.getX(),aa.getY()),75,100);
	vitesse = 5;
	
    }
    
    // Constructeur avec une position et une vitesse en parametre
    public Ennemi_InitialDrift(Point aa, int vit){
	textEnnemi = new Texture("voiture.jpg",new Point(aa.getX(),aa.getY()),75,100);
	vitesse = vit;
	
    }
    
    // Constructeur avec une position, une vitesse et une largeur en parametre
    public Ennemi_InitialDrift(Point aa, int vit, int larg ){
	textEnnemi = new Texture("voiture.jpg",new Point(aa.getX(),aa.getY()),larg,100);
	vitesse = vit;
	
    }
    
    // Constructeur avec une position, une vitesse, une largeur et une hauteur en parametre
    public Ennemi_InitialDrift(Point aa, int vit, int larg, int haut ){
	textEnnemi = new Texture("voiture.jpg",new Point(aa.getX(),aa.getY()),larg,haut);
	vitesse = vit;
	
    }
    
    
    
    ////////////////////////////////// Accesseurs & Mutateurs \\\\\\\\\\\\\\\\\\\\\\\\\\\ \
    
    
    // Texture
    
    public Texture getTextureEnnemi(){
	return textEnnemi;
    }
    
    public void setTextureEnnemi(Texture text){
	textEnnemi = text;
    }
    
    // Vitesse
    
    public int getVitesse(){
	return vitesse; 
    }
    
    public void setVitesse(int vit){
	vitesse = vit;
	
    }
    
    
    
    ////////////////////////////////////////// Methodes \\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\ \
    


    //intersection
    public boolean intersection(Ennemi_InitialDrift e){
	return textEnnemi.getBoiteEnglobante().intersection(e.getTextureEnnemi());
    }



    //equals
    public boolean equals(Ennemi_InitialDrift ee){
	
	return textEnnemi == ee.textEnnemi && vitesse == ee.vitesse;
	
    }
    
    
    //toString
    public String toString(){
	
	return new String("Texture: "+textEnnemi+"\n Vitesse: "+vitesse);
	
    }

   
    
}
