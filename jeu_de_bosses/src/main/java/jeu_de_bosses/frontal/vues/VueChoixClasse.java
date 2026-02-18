package jeu_de_bosses.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.Event;
import ca.ntro.app.frontend.ViewFx;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import jeu_de_bosses.frontal.evenements.pages1;

public class VueChoixClasse extends ViewFx {

    @FXML
    private Button boutonA;

    @Override
    public void initialize() {
        Ntro.assertNotNull(boutonA);
        Ntro.assertNotNull(labelClasses);
        boutonA.setOnAction(evtFx -> {

            Ntro.newEvent(pages1.class).trigger();

        });
    }

    @FXML
    private Label labelClasses;

    public void afficherClasses(String texte) {
        labelClasses.setText(texte);
    }
}