package JeuDeBosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("Titre").contains(subTasks -> {
            premierAffichage(subTasks);
        });
    }

    private static void premierAffichage(FrontendTasks tasks) {
        tasks.task("Fenetre").waitsFor(window()).executes(inputs -> {
            var fenetre = inputs.get(window());
            fenetre.setTitle("Jeu de Boss");
            fenetre.fullscreen(true);
            fenetre.show();
        });

    }

}
