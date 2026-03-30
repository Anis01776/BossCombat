package pong.commun;

import ca.ntro.app.common.ServerRegistrar;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import pong.commun.messages.MsgA;
import pong.commun.modeles.ModeleA;
import pong.commun.valeurs.ValeurA;

public class DeclarationsPong {

	public static void declarerModeles(ModelRegistrar registrar) {
		registrar.registerModel(ModeleA.class);
		registrar.registerValue(ValeurA.class);
	}

	public static void declarerMessages(MessageRegistrar registrar) {
		registrar.registerMessage(MsgA.class);
	}

	public static void declarerServeur(ServerRegistrar registrar) {
		registrar.registerName("localhost");
		registrar.registerPort(8888);
	}

}
