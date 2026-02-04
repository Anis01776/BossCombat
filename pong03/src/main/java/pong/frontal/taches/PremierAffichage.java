package pong.frontal.taches;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import pong.frontal.vues.VueFileAttente;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.services.Window;

public class PremierAffichage {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("PremierAffichage")

				.waitsFor("CreerVues")

				.contains(subTasks -> {

					installerVueFileAttente(subTasks);

					afficherFenetre(subTasks);

				});
	}

	private static void installerVueFileAttente(FrontendTasks subTasks) {

		subTasks.task("installerVueFileAttente")

				.waitsFor(window())

				.waitsFor(created(VueFileAttente.class))

				.executes(inputs -> {

					VueFileAttente vueFileAttente = inputs.get(created(VueFileAttente.class));
					Window window = inputs.get(window());

					window.installRootView(vueFileAttente);
				});
	}

	private static void afficherFenetre(FrontendTasks tasks) {

		tasks.task("afficherFenetre")

				.waitsFor(window())

				.executes(inputs -> {

					Window window = inputs.get(window());

					window.show();

				});
	}

}
//