package depart.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import depart.commun.enums.ActionJoueur;
import depart.commun.enums.Position;
import depart.commun.monde2d.MondeDepart2d;
import depart.frontal.controles.CanvasB;
import depart.frontal.evenements.EvtA;
import depart.frontal.evenements.EvtBougerPalette;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class VueB extends ViewFx {

	@FXML
	private Button boutonA;

	@FXML
	private CanvasB canvas;

	@Override
	public void initialize() {
		Ntro.assertNotNull(boutonA);
		Ntro.assertNotNull(canvas);

		boutonA.setOnAction(evtFx -> {

			Ntro.newEvent(EvtA.class).trigger();

		});

		rootNode().setFocusTraversable(true);
		rootNode().requestFocus();
		rootNode().addEventFilter(KeyEvent.KEY_PRESSED, evtFx -> {

			if (evtFx.getCode().equals(KeyCode.W)) {

				Ntro.newEvent(EvtBougerPalette.class)
						.setPosition(Position.GAUCHE)
						.setActionJoueur(ActionJoueur.MONTER)
						.trigger();

			} else if (evtFx.getCode().equals(KeyCode.S)) {

				Ntro.newEvent(EvtBougerPalette.class)
						.setPosition(Position.GAUCHE)
						.setActionJoueur(ActionJoueur.DESCENDRE)
						.trigger();

			} else if (evtFx.getCode().equals(KeyCode.UP)) {

				Ntro.newEvent(EvtBougerPalette.class)
						.setPosition(Position.DROITE)
						.setActionJoueur(ActionJoueur.MONTER)
						.trigger();

			} else if (evtFx.getCode().equals(KeyCode.DOWN)) {

				Ntro.newEvent(EvtBougerPalette.class)
						.setPosition(Position.DROITE)
						.setActionJoueur(ActionJoueur.DESCENDRE)
						.trigger();
			}
		});

		rootNode().addEventFilter(KeyEvent.KEY_RELEASED, evtFx -> {

			Ntro.newEvent(EvtBougerPalette.class)
					.setPosition(Position.GAUCHE)
					.setActionJoueur(ActionJoueur.ARRETER)
					.trigger();

			Ntro.newEvent(EvtBougerPalette.class)
					.setPosition(Position.DROITE)
					.setActionJoueur(ActionJoueur.ARRETER)
					.trigger();
		});
	}

	public void methodeA(MondeDepart2d monde2d) {
		monde2d.drawOn(canvas);
	}

}
