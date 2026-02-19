package jeu_de_bosses.frontal.vues;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.Event;
import ca.ntro.app.frontend.ViewFx;
import javafx.scene.control.Label;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import jeu_de_bosses.commun.messages.MsgAjouterClasse;
import jeu_de_bosses.frontal.evenements.pages1;
import jeu_de_bosses.maquettes.MaquetteClasse;

public class VueChoixClasse extends ViewFx {

    @FXML
    private Button boutonA;

    @FXML
    private Button ajouterClasse;

    @Override
    public void initialize() {
        Ntro.assertNotNull(boutonA);
        Ntro.assertNotNull(labelClasses);
        Ntro.assertNotNull(ajouterClasse);
        boutonA.setOnAction(evtFx -> {

            Ntro.newEvent(pages1.class).trigger();

        });
        ajouterClasse.setOnAction(evtFx -> {
            Ntro.newMessage(MsgAjouterClasse.class).setNomClasse(MaquetteClasse.nomClasse())
                    .setHp(MaquetteClasse.statAuHasard())
                    .setStr(MaquetteClasse.statAuHasard())
                    .setAgl(MaquetteClasse.statAuHasard())
                    .setEnd(MaquetteClasse.statAuHasard())
                    .setLvl(MaquetteClasse.statAuHasard())
                    .send();
        });
    }

    @FXML
    private Label labelClasses;

    public void afficherClasses(String texte) {
        labelClasses.setText(texte);
    }
}