package depart.frontal.taches;

import static ca.ntro.app.tasks.frontend.FrontendTasks.*;

import ca.ntro.app.tasks.frontend.FrontendTasks;
import depart.frontal.evenements.EvtA;
import depart.frontal.evenements.EvtB;
import depart.frontal.evenements.EvtChangerRegion;
import depart.frontal.vues.VueA;
import depart.frontal.vues.VueB;
import depart.frontal.vues.VueRacine;

public class TachesC {

	public static void creerTaches(FrontendTasks tasks) {

		tasks.taskGroup("TachesC")

				.waitsFor("TachesB")

				.contains(subTasks -> {

					tacheC1(subTasks);

					tacheC2(subTasks);

					changerRegion(subTasks);
				});
	}

	private static void tacheC1(FrontendTasks tasks) {

		tasks.task("tacheC1")

				.waitsFor(event(EvtA.class))

				.waitsFor(created(VueRacine.class))

				.waitsFor(created(VueA.class))

				.executes(inputs -> {

					inputs.cancelTask("tacheC2");

					var objA = inputs.get(event(EvtA.class));
					var objB = inputs.get(created(VueRacine.class));
					var objC = inputs.get(created(VueA.class));

					objA.methodeA(objB, objC);

				});
	}

	private static void tacheC2(FrontendTasks subTasks) {

		subTasks.task("tacheC2")

				.waitsFor(event(EvtB.class))

				.waitsFor(created(VueRacine.class))

				.waitsFor(created(VueB.class))

				.executes(inputs -> {

					inputs.cancelTask("tacheC1");

					var objD = inputs.get(event(EvtB.class));
					var objE = inputs.get(created(VueRacine.class));
					var objF = inputs.get(created(VueB.class));

					objD.methodeA(objE, objF);

				});

	}

	private static void changerRegion(FrontendTasks subTasks) {

		subTasks.task("changerRegion")

				.waitsFor(event(EvtChangerRegion.class))

				.executes(inputs -> {

					EvtChangerRegion evtChangerRegion = inputs.get(event(EvtChangerRegion.class));

					evtChangerRegion.appliquer();

				});

	}
}