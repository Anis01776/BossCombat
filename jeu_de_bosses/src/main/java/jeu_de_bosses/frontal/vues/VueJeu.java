package jeu_de_bosses.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import jeu_de_bosses.commun.enums.ActionJoueur;
import jeu_de_bosses.commun.monde2d.Monde2d;
import jeu_de_bosses.frontal.controles.CanvasJeu;
import jeu_de_bosses.frontal.evenements.EvtBougerJoueur;

public class VueJeu extends ViewFx {
    @FXML
    private CanvasJeu canvas;

    @Override
    public void initialize() {
        Ntro.assertNotNull(canvas);

        rootNode().setFocusTraversable(true);
        rootNode().requestFocus();
        rootNode().addEventFilter(KeyEvent.KEY_PRESSED, evtFx -> {

            if (evtFx.getCode().equals(KeyCode.A) || evtFx.getCode().equals(KeyCode.LEFT)) {
                Ntro.newEvent(EvtBougerJoueur.class)
                        .setActionJoueur(ActionJoueur.RECULER)
                        .trigger();
            } else if (evtFx.getCode().equals(KeyCode.D) || evtFx.getCode().equals(KeyCode.RIGHT)) {
                Ntro.newEvent(EvtBougerJoueur.class)
                        .setActionJoueur(ActionJoueur.AVENCER)
                        .trigger();
            }
        });
        rootNode().addEventFilter(KeyEvent.KEY_RELEASED, evtFx -> {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.ARRETER)
                    .trigger();
        });
    }

    public void dessinerMonde(Monde2d monde2d) {
        monde2d.drawOn(canvas);
    }
}
