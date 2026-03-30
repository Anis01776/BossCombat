package jeu_de_bosses;

import ca.ntro.app.NtroClientFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import jeu_de_bosses.commun.DeclarationsJeu;
import jeu_de_bosses.dorsal.DorsalDistantJeu;
import jeu_de_bosses.frontal.FrontalProjet;

public class ClientJeu implements NtroClientFx {

    public static void main(String[] args) {
        NtroClientFx.launch(args);
    }

    @Override
    public void registerFrontend(FrontendRegistrarFx registrar) {
        registrar.registerFrontend(FrontalProjet.class);
    }

    @Override
    public void registerBackend(BackendRegistrar registrar) {
        registrar.registerBackend(DorsalDistantJeu.class);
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
