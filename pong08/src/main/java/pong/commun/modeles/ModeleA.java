package pong.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WriteObjectGraph;
import pong.commun.valeurs.ValeurA;
import pong.frontal.vues.VueA;

public class ModeleA implements Model, WriteObjectGraph {

	private boolean attrA = false;
	private double  attrB = 10.0;

	private List<ValeurA> valeurs = new ArrayList<>();

	public void methodeC(VueA vueA) {
		
		vueA.methodC(attrA);

		vueA.methodD(attrB);

		vueA.methodeE();
		for(ValeurA valeur : valeurs) {
			vueA.methodeF(valeur);
		}
	}

	public void methodeA(String paramA, int paramB) {

		valeurs.add(new ValeurA(paramA, paramB));
	}

}
