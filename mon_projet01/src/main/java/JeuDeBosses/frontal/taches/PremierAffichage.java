package JeuDeBosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import javafx.stage.Window;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import JeuDeBosses.frontal.vues.VueFileAttente;

public class PremierAffichage {

    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("Titre").waitsFor("CreerVues").contains(subTasks -> {
            installerVueFileAttente(subTasks);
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

    private static void installerVueFileAttente(FrontendTasks subTasks){
        subTasks.task("installerVueFileAttente").waitsFor(window()).waitsFor(created(VueFileAttente.class)).executes( inputs -> {

            VueFileAttente vueFileAttente = inputs.get(created(VueFileAttente.class));
            var fenetre = inputs.get(window());
            fenetre.installRootView(vueFileAttente);
        });
    }
}