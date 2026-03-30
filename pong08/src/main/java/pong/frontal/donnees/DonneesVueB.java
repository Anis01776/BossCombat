package pong.frontal.donnees;

import ca.ntro.app.frontend.ViewData;
import pong.commun.monde2d.MondeDepart2d;
import pong.frontal.vues.VueB;

public class DonneesVueB implements ViewData {
	
	private MondeDepart2d monde2d = new MondeDepart2d();

	public void methodeA(double paramA) {
		monde2d.onTimePasses(paramA);
	}

	public void methodeB(VueB paramB) {
		paramB.methodeA(monde2d);
	}

}
