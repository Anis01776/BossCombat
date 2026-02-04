package JeuDeBosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import javafx.stage.Window;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import JeuDeBosses.frontal.vues.ChoixClasse;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("PremierAffichage").waitsFor("CreerVues").contains(subTasks -> {
            installerChoixClasse(subTasks);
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

    private static void installerChoixClasse(FrontendTasks subTasks) {
        subTasks.task("choixClasse").waitsFor(window()).waitsFor(created(ChoixClasse.class)).executes(inputs -> {

            ChoixClasse choixClasse = inputs.get(created(ChoixClasse.class));
            var fenetre = inputs.get(window());
            fenetre.installRootView(choixClasse);
        });
    }
}