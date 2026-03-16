package jeu_de_bosses.frontal.evenements;

import ca.ntro.app.events.Event;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueRacine;

public class EvtAfficherVueChoixClasse extends Event {
    public EvtAfficherVueChoixClasse changerVue2(VueRacine vueRacine, VueChoixClasse vueChoixClasse) {

        vueRacine.afficherVue(vueChoixClasse);

        return this;

    }
}