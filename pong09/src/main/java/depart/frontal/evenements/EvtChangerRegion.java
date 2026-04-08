package depart.frontal.evenements;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.Event;
import depart.commun.enums.Region;
import depart.commun.modeles.ModeleA;

public class EvtChangerRegion extends Event {

    private Region region;

    public EvtChangerRegion setRegion(Region region) {
        this.region = region;
        return this;
    }

    public void appliquer() {
        Ntro.session().setModelSelection(ModeleA.class, region.name());
    }

}
