package jeu_de_bosses;

import ca.ntro.app.NtroServerFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.common.ServerRegistrar;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import jeu_de_bosses.commun.DeclarationsJeu;
import jeu_de_bosses.dorsal.DorsalProjet;

public class ServeurJeu implements NtroServerFx {

    public static void main(String[] args) {
        NtroServerFx.launch(args);
    }

    @Override
    public void registerServer(ServerRegistrar registrar) {
        DeclarationsJeu.declarerServer(registrar);
    }

    @Override
    public void registerBackend(BackendRegistrar registrar) {
        registrar.registerBackend(DorsalProjet.class);
    }

    @Override
    public void registerMessages(MessageRegistrar registrar) {
        DeclarationsJeu.declarerMessages(registrar);
    }

    @Override
    public void registerModels(ModelRegistrar registrar) {
        DeclarationsJeu.declarerModeles(registrar);
    }

}
