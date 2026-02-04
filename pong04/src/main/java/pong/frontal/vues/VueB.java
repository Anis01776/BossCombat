package pong.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import pong.frontal.evenements.EvtA;

public class VueB extends ViewFx {

	@FXML
	private Button boutonA;


	@Override
	public void initialize() {
		Ntro.assertNotNull(boutonA);
		
		boutonA.setOnAction(evtFx -> {

			Ntro.newEvent(EvtA.class).trigger();
			
		});
	}

}
