package depart.commun.modeles;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WriteObjectGraph;
import depart.frontal.vues.VueB;

public class ModeleB implements Model, WriteObjectGraph {
	
	private double attrA = 0.0;

	public void methodeA(double paramA) {
		attrA = paramA;
	}

	public void methodeB(VueB paramB) {
		paramB.methodeB(attrA);
	}

}
