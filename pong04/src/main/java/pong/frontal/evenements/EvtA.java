package pong.frontal.evenements;

import ca.ntro.app.events.Event;
import pong.frontal.vues.VueA;
import pong.frontal.vues.VueRacine;

public class EvtA extends Event {

	public EvtA methodeA(VueRacine vueRacine, VueA vueFileAttente) {

		vueRacine.methodeA(vueFileAttente);

		return this;

	}//

}
