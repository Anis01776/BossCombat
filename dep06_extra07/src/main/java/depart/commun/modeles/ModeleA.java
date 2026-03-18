package depart.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import depart.commun.valeurs.ValeurA;
import depart.commun.valeurs.ValeurParent;
import depart.frontal.vues.VueA;

public class ModeleA implements Model, WatchJson, WriteObjectGraph {

	private boolean attrA = false;
	private double  attrB = 10.0;

	private List<ValeurParent> valeurs = new ArrayList<>();

	public void methodeC(VueA vueA) {
		
		vueA.methodC(attrA);

		vueA.methodD(attrB);

		vueA.methodeE();
		for(ValeurParent valeur : valeurs) {
			vueA.methodeF(valeur);
		}
	}

	public void methodeA(ValeurParent paramA) {

		valeurs.add(paramA);
	}

}
