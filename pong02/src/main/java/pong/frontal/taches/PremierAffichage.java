package pong.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.services.Window;

public class PremierAffichage {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("PremierAffichage")

				.contains(subTasks -> {

					afficherFenetre(subTasks);

				});
	}

	private static void tacheB(FrontendTasks tasks) {

		tasks.task("tacheB")

				.waitsFor(window())

				.executes(inputs -> {

					var valeurB = inputs.get(window());

					valeurB.show();

				});
	}

	private static void afficherFenetre(FrontendTasks subTasks) {

		subTasks.task("afficherFenetre")

				.waitsFor(window())

				.executes(inputs -> {

					Window window = inputs.get(window());

					window.show();

				});
	}

}
