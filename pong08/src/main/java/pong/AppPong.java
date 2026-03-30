package pong;

import ca.ntro.app.NtroAppFx;
import ca.ntro.app.backend.BackendRegistrar;
import ca.ntro.app.frontend.FrontendRegistrarFx;
import ca.ntro.app.messages.MessageRegistrar;
import ca.ntro.app.models.ModelRegistrar;
import pong.commun.DeclarationsPong;
import pong.dorsal.DorsalDepart;
import pong.frontal.FrontalDepart;

public class AppPong implements NtroAppFx {
	
	public static void main(String[] args) {
		NtroAppFx.launch(args);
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
	public void registerFrontend(FrontendRegistrarFx registrar) {

		registrar.registerFrontend(FrontalDepart.class);
	}

	@Override
	public void registerBackend(BackendRegistrar registrar) {

		registrar.registerBackend(DorsalDepart.class);
	}

}
