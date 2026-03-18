package depart.commun.valeurs;

import depart.frontal.fragments.FragmentA;
import depart.frontal.fragments.FragmentParent;

public class ValeurA extends ValeurParent {
	
	private int    attrB;

	public ValeurA(String attrA, int attrB) {
		super(attrA);
		
		this.attrB = attrB;
	}

	@Override
	public void methodeA(FragmentParent paramA) {
		super.methodeA(paramA);
		
		if(paramA instanceof FragmentA) {
			
			((FragmentA) paramA).methodeB(attrB);
		}
	}

}
