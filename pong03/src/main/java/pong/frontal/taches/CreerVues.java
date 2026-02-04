package pong.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import pong.frontal.vues.VueFileAttente;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.frontend.ViewLoader;

public class CreerVues {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("CreerVues")

				.waitsFor(viewLoaders())

				.contains(subTasks -> {

					tacheA(subTasks);

				});
	}

	private static void tacheA(FrontendTasks subTasks) {

		subTasks.task(create(VueFileAttente.class))

				.waitsFor(viewLoader(VueFileAttente.class))

				.executesAndReturnsValue(inputs -> {

					ViewLoader<VueFileAttente> viewLoader = inputs.get(viewLoader(VueFileAttente.class));
					VueFileAttente vueFileAttente = viewLoader.createView();

					return vueFileAttente;
				});
	}

}
//