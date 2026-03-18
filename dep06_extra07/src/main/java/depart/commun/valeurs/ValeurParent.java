package depart.commun.valeurs;

import ca.ntro.app.models.ModelValue;
import depart.frontal.fragments.FragmentParent;

public class ValeurParent implements ModelValue {
	
	private String attrA;

	public ValeurParent(String attrA) {
		this.attrA = attrA;
	}

	public void methodeA(FragmentParent paramA) {
		paramA.methodeA(attrA);
	}

}
