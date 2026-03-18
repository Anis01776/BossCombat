package depart.commun.valeurs;

import ca.ntro.app.models.ModelValue;
import depart.frontal.fragments.FragmentA;

public class ValeurA implements ModelValue {
	
	private String id;
	private String attrA;
	private int    attrB;

	public ValeurA(String id, String attrA, int attrB) {
		this.id = id;
		this.attrA = attrA;
		this.attrB = attrB;
	}

	public void methodeA(FragmentA paramA) {
		paramA.methodeC(id);

		paramA.methodeA(attrA);
		paramA.methodeB(attrB);
	}

	public boolean methodeC(String id) {
		return this.id.equals(id);
	}


}
