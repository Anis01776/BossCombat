package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.evenements.pages1;
import jeu_de_bosses.frontal.evenements.pages2;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;
import jeu_de_bosses.frontal.vues.VueChoixClasse;

public class ConnecterVues {
    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("ConnecterVues").waitsFor("PremierAffichage").contains(subTasks -> {
            afficherVueMenu(subTasks);
            afficherChoixClasse(subTasks);
        });
    }

    private static void afficherVueMenu(FrontendTasks tasks) {

        tasks.task("afficherVueMenu")

                .waitsFor(event(pages1.class))

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueMenu.class))

                .executes(inputs -> {

                    var event = inputs.get(event(pages1.class));
                    var racine = inputs.get(created(VueRacine.class));
                    var vueMenu = inputs.get(created(VueMenu.class));

                    event.changerVue1(racine, vueMenu);

                });
    }

    private static void afficherChoixClasse(FrontendTasks subTasks) {

        subTasks.task("afficherChoixClasse")

                .waitsFor(event(pages2.class))

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueChoixClasse.class))

                .executes(inputs -> {

                    var event = inputs.get(event(pages2.class));
                    var racine = inputs.get(created(VueRacine.class));
                    var vueChoixClasse = inputs.get(created(VueChoixClasse.class));

                    event.changerVue2(racine, vueChoixClasse);

                });

    }
}
