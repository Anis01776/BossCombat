package depart.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.World2dFx;
import depart.commun.enums.ActionJoueur;
import depart.commun.enums.Position;

public class MondeDepart2d extends World2dFx {

	Palette2d paletteGauche = new Palette2d(Position.GAUCHE);
	Palette2d paletteDroite = new Palette2d(Position.DROITE);

	public MondeDepart2d() {
		super();

		addObject2d("balle", 2, new Balle2d(paletteGauche, paletteDroite));

		addObject2d("gauche", 2, paletteGauche);
		addObject2d("droite", 2, paletteDroite);

		addObject2d("terrain", 1, new Terrain2dDepart());
	}

	@Override
	protected void onMouseEventNotConsumed(World2dMouseEventFx mouseEvent) {

	}

	public void bougerPalette(Position position, ActionJoueur actionJoueur) {
		if (position == Position.GAUCHE) {

			paletteGauche.bouger(actionJoueur);

		} else {

			paletteDroite.bouger(actionJoueur);
		}
	}

}
