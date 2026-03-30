package depart.commun.messages;

import ca.ntro.app.messages.Message;
import depart.commun.enums.ActionJoueur;
import depart.frontal.donnees.DonneesVueB;

public class MsgPropagerActionJoueur extends Message<MsgPropagerActionJoueur> {
	
	private ActionJoueur action;
	
	public MsgPropagerActionJoueur setAction(ActionJoueur action) {
		this.action = action;
		return this;
	}

	public void appliquer(DonneesVueB paramA) {
		paramA.reagirActionJoueur(action);
	}

}
