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

	private List<PartieEnFile> parties = new ArrayList<>();

	private boolean attrA = false;
	private double attrB = 10.0;

	private List<PartieEnFile> valeurs = new ArrayList<>();

	public void methodeC(VueA vueA) {

		vueA.methodeA(this.toString());
	}

	public String toString() {

		StringBuilder builder = new StringBuilder();

		builder.append("prochainId: " + prochainId);
		builder.append(System.lineSeparator());
		builder.append(System.lineSeparator());

		builder.append("parties: ");
		builder.append(System.lineSeparator());

		for (PartieEnFile valeur : parties) {

			builder.append("  ");
			builder.append(valeur.toString());
			builder.append(System.lineSeparator());
		}

		return builder.toString();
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
