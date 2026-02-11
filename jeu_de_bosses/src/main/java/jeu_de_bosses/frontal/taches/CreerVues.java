package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoader;
import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoaders;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.vues.VueMenu;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class CreerVues {
    public static void CreerTaches(FrontendTasks tasks) {
        tasks.taskGroup("CreerVues")
                .waitsFor(viewLoaders())
                .contains(subTasks -> {
                    creerMenu(subTasks);
                });
    }

    public static void creerMenu(FrontendTasks subTasks) {
        subTasks.task(create(VueMenu.class))
                .waitsFor(viewLoader(VueMenu.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<VueMenu> viewLoader = inputs.get(viewLoader(VueMenu.class));
                    VueMenu vueFileAttente = viewLoader.createView();
                    return vueFileAttente;

                });
    }
}
