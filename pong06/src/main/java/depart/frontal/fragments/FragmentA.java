package depart.frontal.fragments;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFragmentFx;
import depart.frontal.evenements.EvtB;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class FragmentA extends ViewFragmentFx {
	@FXML
	private Button boutonA;

	private String texteA = "";
	private String texteB = "";
	@FXML
	private Label labelA;

	@FXML
	private Label labelB;

	@Override
	public void initialize() {
		Ntro.assertNotNull(labelA);
		Ntro.assertNotNull(labelB);
		Ntro.assertNotNull(boutonA);

		boutonA.setOnAction(evtFx -> {

			Ntro.newEvent(EvtB.class).trigger();

		});
	}

	public void methodeA(String paramA) {
		texteA = paramA;
		afficherNoms();
	}

	private void afficherNoms() {
		labelA.setText(texteA + " VS " + texteB);
	}

	public void methodeB(String paramB) {
		texteB = paramB;
		afficherNoms();
	}

	public void methodeC(String format) {
		labelB.setText(format);
	}

}
