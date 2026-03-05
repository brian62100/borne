package projet.InitialDrift;



class Main_InitialDrift{


    //Attributs

		
    public static void main(String[] args){

	//attributs
	int i42 = 0;
	Jeu_InitialDrift j = new Jeu_InitialDrift();



	// Jeu 
	    
	while(true){
	    j.AvancerUnPasDeTemps();
	    j.getFenetre().rafraichir();
	    if(i42==15){
		j.GenererDecor();
		j.GenererEnnemi();
		i42=0;
	    }
	    i42++;
	    j.fin();
	}
	
    }			
}
