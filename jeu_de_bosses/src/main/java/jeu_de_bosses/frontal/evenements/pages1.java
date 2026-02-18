package jeu_de_bosses.frontal.evenements;

import ca.ntro.app.events.Event;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;

public class pages1 extends Event {

    public pages1 changerVue1(VueRacine vueRacine, VueMenu vueMenu) {
        vueRacine.afficherVue(vueMenu);
        return this;
    }
}
