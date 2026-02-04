package pong.frontal.evenements;

import ca.ntro.app.events.Event;
import pong.frontal.vues.VueB;
import pong.frontal.vues.VueRacine;

public class EvtB extends Event {
	
	public EvtB methodeA(VueRacine vueRacine, VueB vueB) {

		 vueRacine.methodeA(vueB);
		 
		 return this;

	}

}
