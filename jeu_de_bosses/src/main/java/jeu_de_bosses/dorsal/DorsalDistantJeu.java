package jeu_de_bosses.dorsal;

import ca.ntro.app.backend.RemoteBackendNtro;
import ca.ntro.app.common.ServerRegistrar;
import jeu_de_bosses.commun.DeclarationsJeu;

public class DorsalDistantJeu extends RemoteBackendNtro{

    @Override
    public void registerServer(ServerRegistrar registrar){
        DeclarationsJeu.declarerServer(registrar);
    }
}
