package JeuDeBosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoader;
import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoaders;

import JeuDeBosses.frontal.vues.VueFileAttente;
import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class CreerVues {
    public static void CreerTaches(FrontendTasks tasks) {
        tasks.taskGroup("CreerVues")
                .waitsFor(viewLoaders())
                .contains(subTasks -> {
                    tacheA(subTasks);
                });
    }

    public static void tacheA(FrontendTasks subTasks) {
        subTasks.task(create(VueFileAttente.class))
                .waitsFor(viewLoader(VueFileAttente.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<VueFileAttente> viewLoader = inputs.get(viewLoader(VueFileAttente.class));
                    VueFileAttente vueFileAttente = viewLoader.createView();
                    return vueFileAttente;

                });
    }
}
