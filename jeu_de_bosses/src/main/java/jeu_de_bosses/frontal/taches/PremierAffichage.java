package jeu_de_bosses.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.commun.modeles.ModeleClasses;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueMenu;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueJeu;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.Ntro;
import ca.ntro.app.services.Window;
import ca.ntro.app.session.Session;

public class PremierAffichage {
    public static void creerTaches(FrontendTasks tasks) {
        tasks.taskGroup("PremierAffichage").waitsFor("CreerVues").contains(subTasks -> {
            installerVueRacine(subTasks);
            premierAffichage(subTasks);
            installerVueMenu(subTasks);
        });
    }

    private static void installerVueRacine(FrontendTasks subTasks) {
        subTasks.task("installerVueRacine")
                .waitsFor(window())
                .waitsFor(created(VueRacine.class))
                .executes(inputs -> {
                    VueRacine vueRacine = inputs.get(created(VueRacine.class));
                    Window fenetre = inputs.get(window());
                    fenetre.installRootView(vueRacine);
                });
    }

    private static void premierAffichage(FrontendTasks tasks) {
        tasks.task("premierAffichage")
                .waitsFor(session(Session.class))
                .waitsFor(window())
                .executes(inputs -> {
                    Session session = inputs.get(session(Session.class));
                    if (session.sessionId().equals("Anis") || session.sessionId().equals("Admin")) {
                        session.setModelSelection(ModeleClasses.class, session.sessionId());
                    } else {
                        session.setModelSelection(ModeleClasses.class, ModeleClasses.class.getSimpleName());
                    }
                    Window fenetre = inputs.get(window());
                    fenetre.setTitle("Jeu de Boss");
                    fenetre.fullscreen(true);
                    fenetre.show();
                });

    }

    private static void installerVueMenu(FrontendTasks subTasks) {
        subTasks.task("installerVueMenu")
                .waitsFor(created(VueRacine.class))
                .waitsFor(created(VueMenu.class))
                .waitsFor(created(VueChoixClasse.class))
                .waitsFor(created(VueJeu.class))
                .executes(inputs -> {
                    Ntro.newEvent(EvtAfficherVueMenu.class).trigger();
                });
    }
}