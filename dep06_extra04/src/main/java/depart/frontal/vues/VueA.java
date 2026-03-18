package depart.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import depart.commun.messages.MsgA;
import depart.frontal.evenements.EvtB;
import depart.maquettes.MaquetteDepart;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import javafx.util.Callback;
import depart.frontal.fragments.FragmentA;
import ca.ntro.app.frontend.ViewLoader;
import depart.commun.valeurs.ValeurA;

public class VueA extends ViewFx {

	@FXML
	private Label labelA;

	@FXML
	private Button boutonA;

	@FXML
	private Button boutonB;

	@FXML
	private Label labelB;

	@FXML
	private ComboBox<ValeurA> comboBoxA;

	@FXML
	private Button boutonC;

	private ViewLoader<FragmentA> viewLoader;

	@Override
	public void initialize() {
		Ntro.assertNotNull(labelA);
		Ntro.assertNotNull(boutonA);
		Ntro.assertNotNull(boutonB);
		Ntro.assertNotNull(labelB);
		Ntro.assertNotNull(comboBoxA);
		
		boutonA.setOnAction(evtFx -> {

			Ntro.newEvent(EvtB.class).trigger();
			
		});
		
		boutonB.setOnAction(evtFx -> {
			
			Ntro.newMessage(MsgA.class)
			    .setParamA(MaquetteDepart.chaineAuHasard())
			    .setParamB(MaquetteDepart.entierAuHasard())
			    .send();
			
		});
		
		initialiserComboA();
		
		boutonC.setOnAction(evtFx -> {

			ValeurA valeur = comboBoxA.getSelectionModel().getSelectedItem();
			
			if(valeur != null) {
				valeur.methodeB();
			}
		});
	}

	public void methodeA(String paramA) {
		labelA.setText(paramA);
	}

	public void methodeB(ViewLoader<FragmentA> paramA) {
		this.viewLoader = paramA;
	}

	public void methodC(boolean paramA) {
		labelA.setText(String.valueOf(paramA));
	}

	public void methodD(double paramB) {
		labelB.setText(String.valueOf(paramB));
	}

	public void methodeE() {
		comboBoxA.getItems().clear();
	}

	public void methodeF(ValeurA paramC) {
		comboBoxA.getItems().add(paramC);
	}

	private class ListCellValeurA extends ListCell<ValeurA> {

		@Override
		protected void updateItem(ValeurA item, boolean empty) {
			super.updateItem(item, empty);
			
			if(item == null || empty) {
				
				setText(null);
				setGraphic(null);
				
			}else {
				
				FragmentA fragmentValeurA = viewLoader.createView();
				item.methodeA(fragmentValeurA);
				
				setText(null);
				setGraphic(fragmentValeurA.rootNode());
			}
		}
	}

	private void initialiserComboA() {
		comboBoxA.setCache(false);
		comboBoxA.setButtonCell(new ListCellValeurA());
		comboBoxA.setCellFactory(p -> new ListCellValeurA());
	}
		

}
