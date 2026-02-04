package jeu_de_bosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import javafx.stage.Window;
import jeu_de_bosses.frontal.vues.VueChoixClasse;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("PremierAffichage").waitsFor("CreerVues").contains(subTasks -> {
            installerVueChoixClasse(subTasks);
            premierAffichage(subTasks);
        });
    }

    private static void premierAffichage(FrontendTasks tasks) {
        tasks.task("premierAffichage").waitsFor(window()).executes(inputs -> {
            var fenetre = inputs.get(window());
            fenetre.setTitle("Jeu de Boss");
            fenetre.fullscreen(true);
            fenetre.show();
        });

    }

    private static void installerVueChoixClasse(FrontendTasks subTasks) {
        subTasks.task("installerVueChoixClasse").waitsFor(window()).waitsFor(created(VueChoixClasse.class)).executes(inputs -> {

            VueChoixClasse choixClasse = inputs.get(created(VueChoixClasse.class));
            var fenetre = inputs.get(window());
            fenetre.installRootView(choixClasse);
        });
    }
}