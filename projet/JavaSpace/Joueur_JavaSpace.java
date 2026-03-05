package projet.JavaSpace;


import MG2D.geometrie.*;

class Joueur_JavaSpace{
	

    /*-----Attribut-----*/
    private Texture tex;
    private int vie;
    private int tempVie;
    private int tir;
    private int tempTir;
    private int bonus;
    private int tempBonus;


    /*-----Constructeur-----*/
    public Joueur_JavaSpace(){ // Défault
	tex=new Texture("./projet/JavaSpace/img/player/player1/3.png", new Point(0,0));
	vie=0;
	tempVie=0;
	tir=0;
	tempTir=0;
	bonus=0;
	tempBonus=0;
    }

    public Joueur_JavaSpace(Joueur_JavaSpace a){ // Copie
	tex=new Texture(a.getTex());
	vie=a.getVie();
	tempVie=a.getTempVie();
	tir=a.getTir();
	tempTir=a.getTempTir();
	bonus=a.getBonus();
	tempBonus=a.getTempBonus();
    }

    public Joueur_JavaSpace(Texture tex, int vie, int tempVie, int tir, int tempTir, int bonus, int tempBonus){ // Choix
	this.tex=new Texture(tex);
	this.vie=vie;
	this.tempVie=tempVie;
	this.tir=tir;
	this.tempTir=tempTir;
	this.bonus=bonus;
	this.tempBonus=tempBonus;
    }


    /*-----Get && Set-----*/
    public Texture getTex(){
	return tex;
    }

    public int getVie(){
	return vie;
    }

    public int getTempVie(){
	return tempVie;
    }

    public int getTir(){
	return tir;
    }

    public int getTempTir(){
	return tempTir;
    }

    public int getBonus(){
	return bonus;
    }

    public int getTempBonus(){
	return tempBonus;
    }

    public void setTex(Texture tex){
	this.tex=tex;
    }

    public void setVie(int vie){
	this.vie=vie;
    }

    public void setTempVie(int tempVie){
	this.tempVie=tempVie;
    }

    public void setTir(int tir){
	this.tir=tir;
    }

    public void setTempTir(int tempTir){
	this.tempTir=tempTir;;
    }

    public void getBonus(int bonus){
	this.bonus=bonus;
    }

    public void setTempBonus(int tempBonus){
	this.tempBonus=tempBonus;;
    }


    /*-----Méthode-----*/
    public boolean intersection(Boss_JavaSpace e){
	return tex.intersection(e.getTex());
    }
    public boolean intersection(Ennemi_JavaSpace e){
	return tex.intersection(e.getTex());
    }

    public boolean intersection(Tir t){
	return tex.intersection(t.getTex());
    }

    public boolean intersection(Bonus b){
	return tex.intersection(b.getTex());
    }

    public void bougerJoueur(commun.ClavierBorneArcade cla, int xMin, int xMax, int yMin, int yMax, int xDecalage, int yDecalage){
        if(cla.getJoyJ1GaucheEnfoncee() && tex.getA().getX() > xMin){
            tex.translater(-xDecalage, 0);
        }
        if(cla.getJoyJ1DroiteEnfoncee() && tex.getB().getX() < xMax){
            tex.translater(xDecalage, 0);
        }
        if(cla.getJoyJ1HautEnfoncee() && tex.getA().getY() > yMin){
            tex.translater(0, -yDecalage);    
        }
        if(cla.getJoyJ1BasEnfoncee() && tex.getB().getY() < yMax){
            tex.translater(0, yDecalage);
        }
    }


    public String toString(){
	return "Texture : "+tex+"\nVie : "+vie+"\nTemporisation de vie : "+tempVie+"\nTir : "+tir+"\nTemporisation du tir : "+tempTir+"\nBonus actuel : "+bonus+"\nDuree du bonus actuel : "+tempBonus;
    }

    public boolean equals(Joueur_JavaSpace j){
	return ((tex.equals(j.getTex()))&&(vie==j.vie)&&(tempVie==j.tempVie)&&(tir==j.tir)&&(tempTir==j.tempTir)&&(bonus==j.bonus)&&(tempBonus==j.tempBonus));
    }

}
