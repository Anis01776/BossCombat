package depart.commun.messages;

import ca.ntro.app.messages.Message;
import depart.commun.modeles.ModeleA;
import depart.commun.valeurs.ValeurParent;

public class MsgA extends Message<MsgA> {
	
	private ValeurParent attrA;
	
	public MsgA setParamA(ValeurParent paramA) {
		this.attrA = paramA;
		return this;
	}

	public void methodeA(ModeleA objA) {
		objA.methodeA(attrA);
	}

}
