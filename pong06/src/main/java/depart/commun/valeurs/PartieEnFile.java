package depart.commun.valeurs;

import ca.ntro.app.models.ModelValue;
import depart.frontal.fragments.FragmentA;

public class PartieEnFile implements ModelValue {

	private String idPartie;

	private String idJoueurA;
	private String nomJoueurA;
	private int scoreJoueurA;

	private String idJoueurB;
	private String nomJoueurB;
	private int scoreJoueurB;

	public PartieEnFile(String idPartie,
			String idJoueurA,
			String nomJoueurA,
			int scoreJoueurA,
			String idJoueurB,
			String nomJoueurB,
			int scoreJoueurB) {

		this.idPartie = idPartie;
		this.idJoueurA = idJoueurA;
		this.nomJoueurA = nomJoueurA;
		this.scoreJoueurA = scoreJoueurA;
		this.idJoueurB = idJoueurB;
		this.nomJoueurB = nomJoueurB;
		this.scoreJoueurB = scoreJoueurB;
	}

	public void methodeA(FragmentA paramA) {
		paramA.methodeA(nomJoueurA);

		if (nomJoueurB == null) {
			paramA.methodeB("???");
		} else {
			paramA.methodeB(nomJoueurB);
		}

		paramA.methodeC(String.format("%d-%d", scoreJoueurA, scoreJoueurB));
	}

}
//