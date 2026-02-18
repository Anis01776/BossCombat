package jeu_de_bosses.frontal.vues;

import ca.ntro.app.frontend.ViewFx;

public class VueRacine extends ViewFx {

    @Override
    public void initialize() {

    }

    public void afficherVue(ViewFx paramA) {
        rootNode().getChildren().clear();
        rootNode().getChildren().add(paramA.rootNode());
    }
}