package jeu_de_bosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import javafx.stage.Window;
import jeu_de_bosses.frontal.vues.VueMenu;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("PremierAffichage").waitsFor("CreerVues").contains(subTasks -> {
            installerVueMenu(subTasks);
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

    private static void installerVueMenu(FrontendTasks subTasks) {
        subTasks.task("installerVueMenu").waitsFor(window()).waitsFor(created(VueMenu.class)).executes(inputs -> {

            VueMenu choixClasse = inputs.get(created(VueMenu.class));
            var fenetre = inputs.get(window());
            fenetre.installRootView(choixClasse);
        });
    }
}