package projet.Puissance_X;

interface Joueur_Puissance_X {
	void nouvellePartie(int noJoueur, ConfigurationPartie config);
	int choisirColonne(Plateau grille);
}