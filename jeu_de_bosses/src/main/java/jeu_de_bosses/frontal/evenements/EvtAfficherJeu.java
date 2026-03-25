package jeu_de_bosses.frontal.evenements;

import ca.ntro.app.events.Event;
import jeu_de_bosses.frontal.vues.VueJeu;
import jeu_de_bosses.frontal.vues.VueRacine;

public class EvtAfficherJeu extends Event {
    public EvtAfficherJeu changerVue3(VueRacine vueRacine, VueJeu vueJeu) {

        vueRacine.afficherVue(vueJeu);

        return this;

    }
}
