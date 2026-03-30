package pong;

import ca.ntro.app.NtroServerFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.common.ServerRegistrar;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import pong.commun.DeclarationsPong;
import pong.dorsal.DorsalDepart;

public class ServeurPong implements NtroServerFx {
	
	public static void main(String[] args) {

		NtroServerFx.launch(args);
	}

	@Override
	public void registerModels(ModelRegistrar registrar) {

		DeclarationsPong.declarerModeles(registrar);
	}


	@Override
	public void registerMessages(MessageRegistrar registrar) {

		DeclarationsPong.declarerMessages(registrar);
	}

	@Override
	public void registerBackend(BackendRegistrar registrar) {

		registrar.registerBackend(DorsalDepart.class);
	}

	@Override
	public void registerServer(ServerRegistrar registrar) {
		
		DeclarationsPong.declarerServeur(registrar);
	}

}
