package jeu_de_bosses.frontal.taches;

import ca.ntro.app.frontend.ViewLoader;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.fragments.FragmentClass;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueJeu;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

public class CreerVues {
    public static void CreerTaches(FrontendTasks tasks) {
        tasks.taskGroup("CreerVues")
                .waitsFor(viewLoaders())
                .contains(subTasks -> {
                    creerRacine(subTasks);
                    creerMenu(subTasks);
                    creerChoixClasse(subTasks);
                    creerJeu(subTasks);
                });
    }

    private static void creerRacine(FrontendTasks subTasks) {

        subTasks.task(create(VueRacine.class))

                .waitsFor(viewLoader(VueRacine.class))

                .executesAndReturnsValue(inputs -> {

                    ViewLoader<VueRacine> viewLoader = inputs.get(viewLoader(VueRacine.class));
                    VueRacine vueRacine = viewLoader.createView();

                    return vueRacine;
                });
    }

    public static void creerMenu(FrontendTasks subTasks) {
        subTasks.task(create(VueMenu.class))
                .waitsFor(viewLoader(VueMenu.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<VueMenu> viewLoader = inputs.get(viewLoader(VueMenu.class));
                    VueMenu vueMenu = viewLoader.createView();
                    return vueMenu;

                });
    }

    private static void creerChoixClasse(FrontendTasks subTasks) {

        subTasks.task(create(VueChoixClasse.class))

                .waitsFor(viewLoader(VueChoixClasse.class))

                .waitsFor(viewLoader(FragmentClass.class))

                .executesAndReturnsValue(inputs -> {

                    ViewLoader<FragmentClass> viewLoaderFragments = inputs.get(viewLoader(FragmentClass.class));
                    ViewLoader<VueChoixClasse> viewLoader = inputs.get(viewLoader(VueChoixClasse.class));
                    VueChoixClasse vueChoixClasse = viewLoader.createView();
                    vueChoixClasse.setViewLoader(viewLoaderFragments);
                    return vueChoixClasse;
                });
    }

    private static void creerJeu(FrontendTasks subTasks) {
        subTasks.task(create(VueJeu.class))
                .waitsFor(viewLoader(VueJeu.class))
                .executesAndReturnsValue(inputs -> {
                    ViewLoader<VueJeu> viewLoader = inputs.get(viewLoader(VueJeu.class));
                    VueJeu vueJeu = viewLoader.createView();
                    return vueJeu;
                });
    }
}