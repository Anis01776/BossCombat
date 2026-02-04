package JeuDeBosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoader;
import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoaders;

import JeuDeBosses.frontal.vues.ChoixClasse;
import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class CreerVues {
    public static void CreerTaches(FrontendTasks tasks) {
        tasks.taskGroup("CreerVues")
                .waitsFor(viewLoaders())
                .contains(subTasks -> {
                    creerChoixClasse(subTasks);
                });
    }

    public static void creerChoixClasse(FrontendTasks subTasks) {
        subTasks.task(create(ChoixClasse.class))
                .waitsFor(viewLoader(ChoixClasse.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<ChoixClasse> viewLoader = inputs.get(viewLoader(ChoixClasse.class));
                    ChoixClasse vueFileAttente = viewLoader.createView();
                    return vueFileAttente;

                });
    }
}
