package depart.dorsal.taches;

import static ca.ntro.app.tasks.backend.BackendTasks.*;

import ca.ntro.app.tasks.backend.BackendTasks;
import depart.commun.messages.MsgAjouterPartie;
import depart.commun.modeles.ModeleFileAttente;

public class TachesG {

	public static void creerTaches(BackendTasks tasks) {

		tasks.taskGroup("TachesG")

				.waitsFor(model(ModeleFileAttente.class))

				.contains(subTasks -> {

					tacheG1(subTasks);

				});
	}

	private static void tacheG1(BackendTasks subTasks) {

		subTasks.task("tacheG1")

				.waitsFor(model(ModeleFileAttente.class))

				.waitsFor(message(MsgAjouterPartie.class))

				.executes(inputs -> {

					var objA = inputs.get(message(MsgAjouterPartie.class));
					var objB = inputs.get(model(ModeleFileAttente.class));

					objA.methodeA(objB);

				});
	}

}
