package depart.frontal.fragments;

import ca.ntro.app.Ntro;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FragmentA extends FragmentParent {
	

	@FXML
	private Label labelB;

	@Override
	public void initialize() {
		Ntro.assertNotNull(labelB);
	}


	public void methodeB(int paramB) {
		labelB.setText(String.valueOf(paramB));
	}

}
