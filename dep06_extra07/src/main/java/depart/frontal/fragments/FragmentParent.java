package depart.frontal.fragments;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFragmentFx;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FragmentParent extends ViewFragmentFx {
	
	@FXML
	private Label labelA;


	@Override
	public void initialize() {
		Ntro.assertNotNull(labelA);
	}

	public void methodeA(String paramA) {
		labelA.setText(paramA);
	}


}
