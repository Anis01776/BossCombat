package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.frontend.Tick;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.donnees.DonneesVueJeu;
import jeu_de_bosses.frontal.evenements.EvtBougerJoueur;
import jeu_de_bosses.frontal.vues.VueJeu;

public class TachesJeu {

    public static void creerTaches(FrontendTasks tasks) {
        creerDonneesVueJeu(tasks);
        tasks.taskGroup("TachesJeu")
                .waitsFor(created(DonneesVueJeu.class))
                .contains(subtasks -> {
                    mettreAJourAffichage(subtasks);
                    bougerJoueur(subtasks);
                });
    }

    private static void creerDonneesVueJeu(FrontendTasks tasks) {
        tasks.task(create(DonneesVueJeu.class))
                .waitsFor("afficherJeu")
                .executesAndReturnsValue(inputs -> {
                    DonneesVueJeu donneesVueJeu = new DonneesVueJeu();
                    return donneesVueJeu;
                });
    }

    private static void mettreAJourAffichage(FrontendTasks tasks) {
        tasks.task("mettreAJourAffichage")
                .waitsFor("afficherJeu")
                .waitsFor(clock().nextTick())
                .waitsFor(created(DonneesVueJeu.class))
                .waitsFor(created(VueJeu.class))
                .executes(inputs -> {
                    VueJeu vueJeu = inputs.get(created(VueJeu.class));
                    DonneesVueJeu donneesVueJeu = inputs.get(created(DonneesVueJeu.class));
                    Tick tempsPasse = inputs.get(clock().nextTick());

                    donneesVueJeu.mettreAJourTemps(tempsPasse.elapsedTime());
                    donneesVueJeu.afficherMonde(vueJeu);
                });
    }

    private static void bougerJoueur(FrontendTasks tasks){
        tasks.task("bougerJoueur")
        .waitsFor("afficherJeu")
        .waitsFor(created(DonneesVueJeu.class))
        .waitsFor(event(EvtBougerJoueur.class))
        .executes(inputs -> {
            EvtBougerJoueur evtBougerJoueur = inputs.get(event(EvtBougerJoueur.class));
            DonneesVueJeu donneesVueJeu = inputs.get(created(DonneesVueJeu.class));
            evtBougerJoueur.bougerJoueur(donneesVueJeu);
        });
    }
}
