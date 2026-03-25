package jeu_de_bosses.frontal.evenements;

import ca.ntro.app.events.Event;
import jeu_de_bosses.commun.enums.ActionJoueur;
import jeu_de_bosses.frontal.donnees.DonneesVueJeu;

public class EvtBougerJoueur extends Event {
    private ActionJoueur actionJoueur;

    public EvtBougerJoueur setActionJoueur(ActionJoueur actionJoueur) {
        this.actionJoueur = actionJoueur;
        return this;
    }

    public void bougerJoueur(DonneesVueJeu donneesVueJeu) {
        donneesVueJeu.bougerJoueur(actionJoueur);
    }
}
