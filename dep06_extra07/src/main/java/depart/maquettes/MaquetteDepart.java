package depart.maquettes;

import java.util.List;

import ca.ntro.app.Ntro;
import depart.commun.valeurs.ValeurA;
import depart.commun.valeurs.ValeurB;
import depart.commun.valeurs.ValeurParent;

public class MaquetteDepart {
	
	public static ValeurParent valeurAuHasard() {
		
		ValeurParent valeur;
		
		if(Ntro.random().nextBoolean()) {
			
			valeur = new ValeurA(chaineAuHasard(), entierAuHasard());
			
		}else {

			valeur = new ValeurB(chaineAuHasard(), Ntro.random().nextBoolean());

		}
		
		return valeur;

	}

	public static String chaineAuHasard() {

		List<String> choixDeNoms = List.of("str01", 
				                           "str02", 
				                           "str03", 
				                           "str04", 
				                           "str05", 
				                           "str06", 
				                           "str07");

		return Ntro.random().choice(choixDeNoms);

	}

	public static int entierAuHasard() {

		return Ntro.random().nextInt(30);
	}
}
