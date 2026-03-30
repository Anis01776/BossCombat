package depart.maquettes;

import ca.ntro.app.Ntro;

public class MaquetteDepart {
	
	public static String idAuHasard() {

		return Ntro.random().nextId(4);
	}

}
