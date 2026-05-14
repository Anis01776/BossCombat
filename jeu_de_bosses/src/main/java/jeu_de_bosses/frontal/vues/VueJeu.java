package jeu_de_bosses.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import javafx.fxml.FXML;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import jeu_de_bosses.commun.enums.ActionJoueur;//
import jeu_de_bosses.commun.monde2d.Monde2d;
import jeu_de_bosses.frontal.controles.CanvasJeu;
import jeu_de_bosses.frontal.evenements.EvtBougerJoueur;

public class VueJeu extends ViewFx {
    @FXML
    private CanvasJeu canvas;

    private boolean gauche = false;
    private boolean droite = false;
    private boolean saut = false;
    private long premiereAttaque = 0;

    @Override
    public void initialize() {
        Ntro.assertNotNull(canvas);

        rootNode().setFocusTraversable(true);
        rootNode().requestFocus();
        rootNode().addEventFilter(KeyEvent.KEY_PRESSED, evtFx -> {

            if (evtFx.getCode().equals(KeyCode.A) || evtFx.getCode().equals(KeyCode.LEFT)) {
                gauche = true;
                droite = false;
            }
            if (evtFx.getCode().equals(KeyCode.D) || evtFx.getCode().equals(KeyCode.RIGHT)) {
                droite = true;
                gauche = false;
            }
            if (evtFx.getCode().equals(KeyCode.W) || evtFx.getCode().equals(KeyCode.UP)) {
                saut = true;
            }
            if (evtFx.getCode().equals(KeyCode.SPACE)) {
                premiereAttaque++;
                System.out.println("attack");
            }
            envoyerActions();
        });
        rootNode().addEventFilter(KeyEvent.KEY_RELEASED, evtFx -> {
            if (evtFx.getCode() == KeyCode.A ||
                    evtFx.getCode() == KeyCode.LEFT) {
                gauche = false;
            }
            if (evtFx.getCode() == KeyCode.D ||
                    evtFx.getCode() == KeyCode.RIGHT) {

                droite = false;
            }
            if (evtFx.getCode() == KeyCode.W ||
                    evtFx.getCode() == KeyCode.UP) {

                saut = false;
            }
            if (evtFx.getCode() == KeyCode.SPACE) {
                premiereAttaque = 0;
                System.out.println("relache");
            }

            if (!gauche && !droite && !saut) {
                Ntro.newEvent(EvtBougerJoueur.class)
                        .setActionJoueur(ActionJoueur.ARRETER)
                        .trigger();
            }
        });
    }

    private void envoyerActions() {

        if (gauche) {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.RECULER)
                    .trigger();
        }

        if (droite) {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.AVENCER)
                    .trigger();
        }

        if (!gauche && !droite) {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.ARRETER)
                    .trigger();
        }
        if (saut) {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.SAUTER)
                    .trigger();
        }
        if (premiereAttaque == 1) {
            Ntro.newEvent(EvtBougerJoueur.class)
                    .setActionJoueur(ActionJoueur.ATTAQUER)
                    .trigger();
        }
    }

    public void dessinerMonde(Monde2d monde2d) {
        monde2d.drawOn(canvas);
    }
}
