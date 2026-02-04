package jeu_de_bosses.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.taches.CreerVues;
import jeu_de_bosses.frontal.taches.PremierAffichage;
import jeu_de_bosses.frontal.vues.VueChoixClasse;

// 
public class FrontalProjet implements FrontendFx {

    @Override
    public void createTasks(FrontendTasks tasks) {
        CreerVues.CreerTaches(tasks);
        PremierAffichage.creerTaches(tasks);
    }

    @Override
    public void registerEvents(EventRegistrar registrar) {

    }

    @Override
    public void registerSessionClass(SessionRegistrar registrar) {

    }

    @Override
    public void registerViews(ViewRegistrarFx registrar) {
        registrar.registerDefaultLocale(Ntro.buildLocale("fr"));
        registrar.registerTranslations(Ntro.buildLocale("fr"),
                "/traductions/fr.properties");
        registrar.registerTranslations(Ntro.buildLocale("en"),
                "/traductions/en.properties");
        registrar.registerView(VueChoixClasse.class, "/vues/choix_classe.fxml");
        registrar.registerStylesheet("/styles/dev.css");

    }

}
