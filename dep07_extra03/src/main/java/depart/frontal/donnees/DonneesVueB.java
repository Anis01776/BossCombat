package depart.frontal.donnees;

import ca.ntro.app.frontend.ViewData;
import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.core.NtroCore;
import depart.commun.monde2d.MondeDepart2d;
import depart.frontal.vues.VueB;

public class DonneesVueB implements ViewData {

	private static long CALCULER_FPS_A_CHAQUE_X_MILLISECONDES = 200;
	
	private MondeDepart2d monde2d = new MondeDepart2d();

	public void methodeA(double paramA) {
		monde2d.onTimePasses(paramA);
	}

	public void methodeB(VueB paramB) {
		paramB.methodeC();
		paramB.methodeA(monde2d);
	}

	public void reagirEvtSouris(World2dMouseEventFx evtSouris) {
		monde2d.dispatchMouseEvent(evtSouris);
	}

}
