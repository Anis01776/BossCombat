package jeu_de_bosses.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;
import ca.ntro.app.tasks.backend.BackendTasks;
import jeu_de_bosses.commun.messages.MsgAjouterClasse;
import jeu_de_bosses.commun.modeles.ModeleClasses;

public class AjouterClasse {
    public static void creerTaches(BackendTasks tasks) {

        tasks.taskGroup("AjouterClasse")

                .waitsFor(model(ModeleClasses.class))

                .contains(subTasks -> {

                    GenererClasse(subTasks);

                });
    }

    private static void GenererClasse(BackendTasks subTasks) {

        subTasks.task("GenererClasse")

                .waitsFor(model(ModeleClasses.class))

                .waitsFor(message(MsgAjouterClasse.class))

                .executes(inputs -> {

                    MsgAjouterClasse message = inputs.get(message(MsgAjouterClasse.class));
                    ModeleClasses modele = inputs.get(model(ModeleClasses.class));

                    message.Ajouter(modele);

                });
    }

}
