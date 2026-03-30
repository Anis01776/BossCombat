package jeu_de_bosses.commun;

import ca.ntro.app.common.ServerRegistrar;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import jeu_de_bosses.commun.messages.MsgAjouterClasse;
import jeu_de_bosses.commun.modeles.ModeleClasses;
import jeu_de_bosses.commun.valeurs.ValeurClasses;

public interface DeclarationsJeu {

    public static void declarerModeles(ModelRegistrar registrar) {
        registrar.registerModel(ModeleClasses.class);
        registrar.registerValue(ValeurClasses.class);
    }

    public static void declarerMessages(MessageRegistrar registrar) {
        registrar.registerMessage(MsgAjouterClasse.class);
    }

    public static void declarerServer(ServerRegistrar registrar) {
        registrar.registerName("localhost");
        registrar.registerPort(8888);
    }
}
