package jeu_de_bosses.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import jeu_de_bosses.frontal.evenements.EvtAfficherJeu;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueChoixClasse;

public class VueMenu extends ViewFx {

    @FXML
    private Button boutonClass;

    @FXML
    private Button boutonContinuer;

    @Override
    public void initialize() {
        Ntro.assertNotNull(boutonClass);
        Ntro.assertNotNull(boutonContinuer);
        boutonClass.setOnAction(page2 -> {
            Ntro.newEvent(EvtAfficherVueChoixClasse.class).trigger();
        });
        boutonContinuer.setOnAction(page3 -> {
            Ntro.newEvent(EvtAfficherJeu.class).trigger();
        });
    }

}