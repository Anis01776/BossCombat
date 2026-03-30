package depart.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;

import ca.ntro.app.tasks.backend.BackendTasks;
import depart.commun.messages.MsgC;
import depart.commun.modeles.ModeleB;

public class TachesH {
	
	public static void creerTaches(BackendTasks tasks) {

		tasks.taskGroup("TachesH")

		     .waitsFor(model(ModeleB.class))
		
		     .contains(subTasks -> {
		    	  
		    	 tacheH1(subTasks);

		     });
	}

	private static void tacheH1(BackendTasks subTasks) {

		subTasks.task("tacheH1")

		     .waitsFor(model(ModeleB.class))

		     .waitsFor(message(MsgC.class))

		     .executes(inputs -> {

		    	 var objA = inputs.get(message(MsgC.class));
		    	 var objB = inputs.get(model(ModeleB.class));

		    	 objA.methodeA(objB);

		     });
	}

}
