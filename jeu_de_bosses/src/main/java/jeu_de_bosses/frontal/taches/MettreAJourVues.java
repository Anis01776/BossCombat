package jeu_de_bosses.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;
import ca.ntro.app.frontend.Frontend;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.commun.modeles.ModeleClasses;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueMenu;

public class MettreAJourVues {
    public static void creerTaches(FrontendTasks tasks) {

        tasks.taskGroup("MettreAJourVues")

                .waitsFor("ConnecterVues")

                .contains(subTasks -> {

                    mettreAJourVue(subTasks);

                });
    }

    private static void mettreAJourVue(FrontendTasks tasks) {

        tasks.task("MettreAJourVue")

                .waitsFor(modified(ModeleClasses.class))

                .waitsFor(created(VueChoixClasse.class))

                .executes(inputs -> {

                    var objA = inputs.get(created(VueChoixClasse.class));
                    var objB = inputs.get(modified(ModeleClasses.class));

                    objB.currentValue().mettreAJourVue(objA);

                });
    }
}
