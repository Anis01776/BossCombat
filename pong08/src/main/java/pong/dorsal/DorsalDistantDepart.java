package pong.dorsal;

import ca.ntro.app.backend.RemoteBackendNtro;
import ca.ntro.app.common.ServerRegistrar;
import pong.commun.DeclarationsPong;


public class DorsalDistantDepart extends RemoteBackendNtro {
	
	@Override
	public void registerServer(ServerRegistrar registrar) {
		DeclarationsPong.declarerServeur(registrar);
	}


}
