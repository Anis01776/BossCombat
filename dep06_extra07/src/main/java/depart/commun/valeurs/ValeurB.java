package depart.commun.valeurs;

import ca.ntro.app.models.ModelValue;
import depart.frontal.fragments.FragmentA;
import depart.frontal.fragments.FragmentB;
import depart.frontal.fragments.FragmentParent;

public class ValeurB extends ValeurParent {
	
	private boolean  attrB;

	public ValeurB(String attrA, boolean attrB) {
		super(attrA);
		this.attrB = attrB;
	}

	public void methodeA(FragmentParent paramA) {
		super.methodeA(paramA);
		
		if(paramA instanceof FragmentB) {
			((FragmentB) paramA).methodeC(attrB);
		}
	}

}
