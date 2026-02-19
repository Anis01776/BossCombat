package jeu_de_bosses.dorsal;

import ca.ntro.app.backend.LocalBackendNtro;
import ca.ntro.app.tasks.backend.BackendTasks;
import jeu_de_bosses.dorsal.taches.AjouterClasse;

public class DorsalProjet extends LocalBackendNtro {
    @Override
    public void createTasks(BackendTasks tasks) {

        AjouterClasse.creerTaches(tasks);

    }
}
