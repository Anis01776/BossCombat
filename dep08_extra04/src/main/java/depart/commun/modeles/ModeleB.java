package depart.commun.modeles;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WriteObjectGraph;
import depart.frontal.donnees.DonneesVueB;

public class ModeleB implements Model, WriteObjectGraph {
	
	private double attrA = 0.0;
	private double attrB = 0.0;

	public void methodeA(double paramA, double paramB) {
		this.attrA = paramA;
		this.attrB = paramB;
	}

	public void methodeE(DonneesVueB paramA) {
		
		paramA.methodeE(attrA, attrB);
	}


}
