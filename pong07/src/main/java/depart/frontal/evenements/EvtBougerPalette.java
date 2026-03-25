package depart.frontal.evenements;

import ca.ntro.app.events.Event;
import depart.commun.enums.ActionJoueur;
import depart.commun.enums.Position;
import depart.frontal.donnees.DonneesVueB;

public class EvtBougerPalette extends Event {

    private Position position;
    private ActionJoueur actionJoueur;

    public EvtBougerPalette setPosition(Position position) {
        this.position = position;
        return this;
    }

    public EvtBougerPalette setActionJoueur(ActionJoueur actionJoueur) {
        this.actionJoueur = actionJoueur;
        return this;
    }

    public void bougerPalette(DonneesVueB donneesVueB) {
        donneesVueB.bougerPalette(position, actionJoueur);

    }
}
