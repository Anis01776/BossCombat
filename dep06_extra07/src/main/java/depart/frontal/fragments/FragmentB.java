package depart.frontal.fragments;

import ca.ntro.app.Ntro;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;

public class FragmentB extends FragmentParent {
	
	@FXML
	private CheckBox checkBoxA;

	@Override
	public void initialize() {
		Ntro.assertNotNull(checkBoxA);
	}

	public void methodeC(boolean paramB) {
		checkBoxA.setSelected(paramB);
	}

}
