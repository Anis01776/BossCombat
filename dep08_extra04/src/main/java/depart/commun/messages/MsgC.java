package depart.commun.messages;

import ca.ntro.app.messages.Message;
import depart.commun.modeles.ModeleB;
import depart.commun.monde2d.MondeDepart2d;

public class MsgC extends Message<MsgC> {
	
	private double paramA = 0.0;
	private double paramB = 0.0;

	public MsgC setParamA(double paramA) {
		this.paramA = paramA;
		return this;
	}

	public MsgC setParamB(double paramB) {
		this.paramB = paramB;
		return this;
	}

	public void methodeA(ModeleB paramC) {
		
		paramC.methodeA(paramA, paramB);
		
	}
	

}
