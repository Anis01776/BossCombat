package jeu_de_bosses.frontal.vues;

import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.Ntro;
import ca.ntro.app.frontend.ViewFx;
import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.ntro_core_impl.identifyers.ModelId;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import jeu_de_bosses.commun.messages.MsgAjouterClasse;
import jeu_de_bosses.commun.modeles.ModeleClasses;
import jeu_de_bosses.commun.valeurs.ValeurClasses;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueMenu;
import jeu_de_bosses.frontal.fragments.FragmentClass;
import jeu_de_bosses.frontal.taches.PremierAffichage;
import jeu_de_bosses.maquettes.MaquetteClasse;

public class VueChoixClasse extends ViewFx {

    @FXML
    private Button boutonA;

    @FXML
    private Button ajouterClasse;

    @FXML
    private Pane conteneurA;

    private ViewLoader<FragmentClass> viewLoader;

    @Override
    public void initialize() {
        Ntro.assertNotNull(boutonA);
        Ntro.assertNotNull(conteneurA);
        Ntro.assertNotNull(ajouterClasse);
        boutonA.setOnAction(evtFx -> {

            Ntro.newEvent(EvtAfficherVueMenu.class).trigger();

        });
        ajouterClasse.setOnAction(evtFx -> {
            Ntro.newMessage(MsgAjouterClasse.class).setNomClasse(MaquetteClasse.nomClasse())
                    .setModelSelection(ModeleClasses.class,ModeleClasses.class.getSimpleName())
                    .setHp(MaquetteClasse.statAuHasard())
                    .setStr(MaquetteClasse.statAuHasard())
                    .setAgl(MaquetteClasse.statAuHasard())
                    .setEnd(MaquetteClasse.statAuHasard())
                    .setLvl(MaquetteClasse.statAuHasard())
                    .send();
        });
    }

    public void setViewLoader(ViewLoader<FragmentClass> viewLoader) {
        this.viewLoader = viewLoader;
    }

    public void viderFragment() {
        conteneurA.getChildren().clear();
    }

    public void ajouterFragment(ValeurClasses valeurClasses) {
        FragmentClass fragment = viewLoader.createView();
        valeurClasses.afficherDans(fragment);

        if (conteneurA.getChildren().size() > 0) {
            Pane espacement = new Pane();
            espacement.getStyleClass().add("espacement");
            espacement.getStyleClass().add("petit");

            conteneurA.getChildren().add(espacement);
        }

        conteneurA.getChildren().add(fragment.rootNode());
    }
}//