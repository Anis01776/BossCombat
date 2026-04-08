package depart.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import depart.commun.enums.Region;
import depart.commun.messages.MsgA;
import depart.frontal.evenements.EvtB;
import depart.frontal.evenements.EvtChangerRegion;
import depart.maquettes.MaquetteDepart;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.Pane;
import depart.frontal.fragments.FragmentA;
import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.session.Session;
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
	private Pane conteneurA;

	@FXML
	private ComboBox<Region> comboRegions;

	private ViewLoader<FragmentA> viewLoader;

	private class ListCellRegion extends ListCell<Region> {

		@Override
		protected void updateItem(Region item, boolean empty) {
			super.updateItem(item, empty);
			if (item == null || empty) {
				setText(null);
			} else {
				setText(resources().getString(item.name()));
			}
		}
	}

	@Override
	public void initialize() {
		Ntro.assertNotNull(labelA);
		Ntro.assertNotNull(boutonA);
		Ntro.assertNotNull(boutonB);
		Ntro.assertNotNull(labelB);
		Ntro.assertNotNull(conteneurA);
		Ntro.assertNotNull(comboRegions);

		methodeA(Ntro.session().sessionId());

		boutonA.setOnAction(evtFx -> {

			Ntro.newEvent(EvtB.class).trigger();

		});

		boutonB.setOnAction(evtFx -> {

			Ntro.newMessage(MsgA.class)
					.setParamA(MaquetteDepart.chaineAuHasard())
					.setParamB(MaquetteDepart.entierAuHasard())
					.send();

		});

		comboRegions.setCellFactory(c -> new ListCellRegion());

		for (Region region : Region.values()) {
			comboRegions.getItems().add(region);
		}
		comboRegions.setOnAction(evtFx -> {
			Region regionChoisit = comboRegions.getValue();
			if (regionChoisit != null) {
				Ntro.newEvent(EvtChangerRegion.class).setRegion(regionChoisit).trigger();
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
		conteneurA.getChildren().clear();
	}

	public void methodeF(ValeurA paramC) {
		FragmentA varA = viewLoader.createView();
		paramC.methodeA(varA);

		conteneurA.getChildren().add(varA.rootNode());
	}

}
