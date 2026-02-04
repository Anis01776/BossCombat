package JeuDeBosses.frontal;

import JeuDeBosses.frontal.taches.CreerVues;
import JeuDeBosses.frontal.taches.PremierAffichage;
import JeuDeBosses.frontal.vues.VueFileAttente;
import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;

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
        registrar.registerView(VueFileAttente.class, "/vues/file_attente.fxml");
        registrar.registerStylesheet("/styles/pages1.css");

    }

}
