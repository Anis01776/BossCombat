package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoader;
import static ca.ntro.app.tasks.frontend.FrontendTasks.viewLoaders;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.vues.VueChoixClasse;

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
        subTasks.task(create(VueChoixClasse.class))
                .waitsFor(viewLoader(VueChoixClasse.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<VueChoixClasse> viewLoader = inputs.get(viewLoader(VueChoixClasse.class));
                    VueChoixClasse vueFileAttente = viewLoader.createView();
                    return vueFileAttente;

                });
    }
}
