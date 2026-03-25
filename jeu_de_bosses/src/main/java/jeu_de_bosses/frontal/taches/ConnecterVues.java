package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueMenu;
import jeu_de_bosses.frontal.evenements.EvtAfficherJeu;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueChoixClasse;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueJeu;

public class ConnecterVues {
    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("ConnecterVues").waitsFor("PremierAffichage").contains(subTasks -> {
            afficherVueMenu(subTasks);
            afficherChoixClasse(subTasks);
            afficherJeu(subTasks);
        });
    }

    private static void afficherVueMenu(FrontendTasks tasks) {

        tasks.task("afficherVueMenu")

                .waitsFor(event(EvtAfficherVueMenu.class))

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueMenu.class))

                .executes(inputs -> {

                    EvtAfficherVueMenu event = inputs.get(event(EvtAfficherVueMenu.class));
                    VueRacine racine = inputs.get(created(VueRacine.class));
                    VueMenu vueMenu = inputs.get(created(VueMenu.class));

                    event.changerVue1(racine, vueMenu);

                });
    }

    private static void afficherChoixClasse(FrontendTasks subTasks) {

        subTasks.task("afficherChoixClasse")

                .waitsFor(event(EvtAfficherVueChoixClasse.class))

                .waitsFor(created(VueRacine.class))

                .waitsFor(created(VueChoixClasse.class))

                .executes(inputs -> {

                    EvtAfficherVueChoixClasse event = inputs.get(event(EvtAfficherVueChoixClasse.class));
                    VueRacine racine = inputs.get(created(VueRacine.class));
                    VueChoixClasse vueChoixClasse = inputs.get(created(VueChoixClasse.class));

                    event.changerVue2(racine, vueChoixClasse);

                });

    }

    private static void afficherJeu(FrontendTasks subTasks) {
        subTasks.task("afficherJeu")
                .waitsFor(event(EvtAfficherJeu.class))
                .waitsFor(created(VueRacine.class))
                .waitsFor(created(VueJeu.class))
                .executes(inputs -> {
                    EvtAfficherJeu event = inputs.get(event(EvtAfficherJeu.class));
                    VueRacine racine = inputs.get(created(VueRacine.class));
                    VueJeu vueJeu = inputs.get(created(VueJeu.class));
                    event.changerVue3(racine, vueJeu);
                });
    }
}
