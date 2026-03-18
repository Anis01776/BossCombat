package depart.commun.valeurs;

import ca.ntro.app.Ntro;
import ca.ntro.app.models.ModelValue;
import depart.commun.messages.MsgB;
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
		paramA.methodeA(attrA);
		paramA.methodeB(attrB);
	}

	public boolean methodeC(String id) {
		return this.id.equals(id);
	}

	public void methodeB() {
		Ntro.newMessage(MsgB.class)
		    .setParamA(id)
		    .send();
	}


}
