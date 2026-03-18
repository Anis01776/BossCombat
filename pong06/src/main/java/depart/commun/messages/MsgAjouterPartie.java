package depart.commun.messages;

import ca.ntro.app.messages.Message;
import depart.commun.modeles.ModeleFileAttente;

public class MsgAjouterPartie extends Message<MsgAjouterPartie> {

	private String idJoueurA;
	private String nomJoueurA;
	private int scoreJoueurA;

	private String idJoueurB;
	private String nomJoueurB;
	private int scoreJoueurB;

	public MsgAjouterPartie setIdJoueurA(String idJoueurA) {
		this.idJoueurA = idJoueurA;
		return this;
	}

	public MsgAjouterPartie setNomJoueurA(String nomJoueurA) {
		this.nomJoueurA = nomJoueurA;
		return this;
	}

	public MsgAjouterPartie setScoreJoueurA(int scoreJoueurA) {
		this.scoreJoueurA = scoreJoueurA;
		return this;
	}

	public MsgAjouterPartie setIdJoueurB(String idJoueurB) {
		this.idJoueurB = idJoueurB;
		return this;
	}

	public MsgAjouterPartie setNomJoueurB(String nomJoueurB) {
		this.nomJoueurB = nomJoueurB;
		return this;
	}

	public MsgAjouterPartie setScoreJoueurB(int scoreJoueurB) {
		this.scoreJoueurB = scoreJoueurB;
		return this;
	}

	public void methodeA(ModeleFileAttente objA) {
		objA.methodeA(idJoueurA, nomJoueurA, scoreJoueurA, idJoueurB, nomJoueurB, scoreJoueurB);
	}

}
