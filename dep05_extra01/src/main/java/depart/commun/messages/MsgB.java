package depart.commun.messages;

import ca.ntro.app.messages.Message;
import depart.commun.modeles.ModeleA;

public class MsgB extends Message<MsgB> {
	
	private int paramA;

	public MsgB setParamA(int paramA) {
		this.paramA = paramA;
		return this;
	}

	public void methodeA(ModeleA objA) {
		objA.methodeB(paramA);
	}

}
