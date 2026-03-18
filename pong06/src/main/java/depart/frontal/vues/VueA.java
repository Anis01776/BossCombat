package depart.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import depart.commun.messages.MsgAjouterPartie;
import depart.frontal.evenements.EvtB;
import depart.maquettes.MaquettePartie;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import depart.frontal.fragments.FragmentA;
import ca.ntro.app.frontend.ViewLoader;
import depart.commun.valeurs.PartieEnFile;

public class VueA extends ViewFx {

	@FXML
	private Button boutonB;

	@FXML
	private Pane conteneurA;

	private ViewLoader<FragmentA> viewLoader;

	@Override
	public void initialize() {
		Ntro.assertNotNull(boutonB);
		Ntro.assertNotNull(conteneurA);

		boutonB.setOnAction(evtFx -> {

			Ntro.newMessage(MsgAjouterPartie.class)
					.setIdJoueurA(MaquettePartie.idJoueur())
					.setNomJoueurA(MaquettePartie.nomJoueur())
					.setScoreJoueurA(MaquettePartie.scoreAuHasard())
					.setIdJoueurB(MaquettePartie.idJoueur())
					.setNomJoueurB(MaquettePartie.nomJoueur())
					.setScoreJoueurB(MaquettePartie.scoreAuHasard())
					.send();
		});
	}

	public void methodeB(ViewLoader<FragmentA> paramA) {
		this.viewLoader = paramA;
	}

	public void methodeE() {
		conteneurA.getChildren().clear();
	}

	public void methodeF(PartieEnFile paramC) {
		FragmentA varA = viewLoader.createView();
		paramC.methodeA(varA);

		if (conteneurA.getChildren().size() > 0) {
			Pane espacement = new Pane();
			espacement.getStyleClass().add("espacement");
			espacement.getStyleClass().add("petit");

			conteneurA.getChildren().add(espacement);
		}

		conteneurA.getChildren().add(varA.rootNode());
	}

}
