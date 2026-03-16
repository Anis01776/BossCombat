package jeu_de_bosses.frontal.evenements;

import ca.ntro.app.events.Event;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;

public class EvtAfficherVueMenu extends Event {

    public EvtAfficherVueMenu changerVue1(VueRacine vueRacine, VueMenu vueMenu) {
        vueRacine.afficherVue(vueMenu);
        return this;
    }
}
