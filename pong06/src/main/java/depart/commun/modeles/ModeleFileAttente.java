package depart.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import depart.commun.valeurs.PartieEnFile;
import depart.frontal.vues.VueA;

public class ModeleFileAttente implements Model, WatchJson, WriteObjectGraph {

	private int prochainId = 0;

	private boolean attrA = false;
	private double attrB = 10.0;

	private List<PartieEnFile> parties = new ArrayList<>();

	public void methodeC(VueA vueA) {
		vueA.methodeE();
		for (PartieEnFile valeur : parties) {
			vueA.methodeF(valeur);
		}
	}

	public void methodeA(String idJoueurA,
			String nomJoueurA,
			int scoreJoueurA,
			String idJoueurB,
			String nomJoueurB,
			int scoreJoueurB) {

		parties.add(new PartieEnFile(String.valueOf(prochainId++),
				idJoueurA,
				nomJoueurA,
				scoreJoueurA,
				idJoueurB,
				nomJoueurB,
				scoreJoueurB));
	}

}
