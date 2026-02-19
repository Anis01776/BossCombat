package jeu_de_bosses;

import ca.ntro.app.NtroAppFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import jeu_de_bosses.commun.messages.MsgAjouterClasse;
import jeu_de_bosses.commun.modeles.ModeleClasses;
import jeu_de_bosses.commun.valeurs.ValeurClasses;
import jeu_de_bosses.dorsal.DorsalProjet;
import jeu_de_bosses.frontal.FrontalProjet;
import java.util.Locale;

public class AppJeu implements NtroAppFx {

    public static void main(String[] args) {
        NtroAppFx.launch(args);
    }

    @Override
    public void registerModels(ModelRegistrar registrar) {
        registrar.registerModel(ModeleClasses.class);
        registrar.registerValue(ValeurClasses.class);//
    }

    @Override
    public void registerMessages(MessageRegistrar registrar) {
        registrar.registerMessage(MsgAjouterClasse.class);
    }

    @Override
    public void registerFrontend(FrontendRegistrarFx registrar) {
        registrar.registerFrontend(FrontalProjet.class);
    }

    @Override
    public void registerBackend(BackendRegistrar registrar) {
        registrar.registerBackend(DorsalProjet.class);
    }

}
