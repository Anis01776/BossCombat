package jeu_de_bosses.frontal;

import ca.ntro.app.Ntro;
import ca.ntro.app.events.EventRegistrar;
import ca.ntro.app.frontend.FrontendFx;
import ca.ntro.app.frontend.ViewRegistrarFx;
import ca.ntro.app.session.SessionRegistrar;
import ca.ntro.app.tasks.frontend.FrontendTasks;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueMenu;
import jeu_de_bosses.frontal.fragments.FragmentClass;
import jeu_de_bosses.frontal.evenements.EvtAfficherJeu;
import jeu_de_bosses.frontal.evenements.EvtAfficherVueChoixClasse;
import jeu_de_bosses.frontal.taches.ConnecterVues;
import jeu_de_bosses.frontal.taches.CreerVues;
import jeu_de_bosses.frontal.taches.MettreAJourVues;
import jeu_de_bosses.frontal.taches.PremierAffichage;
import jeu_de_bosses.frontal.taches.TachesJeu;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueJeu;
import jeu_de_bosses.frontal.vues.VueMenu;
import jeu_de_bosses.frontal.vues.VueRacine;

// 
public class FrontalProjet implements FrontendFx {

        @Override
        public void createTasks(FrontendTasks tasks) {
                CreerVues.CreerTaches(tasks);
                PremierAffichage.creerTaches(tasks);
                ConnecterVues.creerTaches(tasks);
                MettreAJourVues.creerTaches(tasks);
                TachesJeu.creerTaches(tasks);
        }

        @Override
        public void registerEvents(EventRegistrar registrar) {
                registrar.registerEvent(EvtAfficherVueMenu.class);
                registrar.registerEvent(EvtAfficherVueChoixClasse.class);
                registrar.registerEvent(EvtAfficherJeu.class);
        }

        @Override
        public void registerSessionClass(SessionRegistrar registrar) {

        }

        @Override
        public void registerViews(ViewRegistrarFx registrar) {
                registrar.registerTranslations(Ntro.buildLocale("fr"),
                                "/traductions/fr.properties");
                registrar.registerTranslations(Ntro.buildLocale("en"),
                                "/traductions/en.properties");
                registrar.registerTranslations(Ntro.buildLocale("he"),
                                "/traductions/he.properties");
                registrar.registerTranslations(Ntro.buildLocale("la"),
                                "/traductions/la.properties");
                registrar.registerDefaultLocale(Ntro.buildLocale("la"));
                registrar.registerView(VueMenu.class, "/vues/menu.fxml");
                registrar.registerView(VueChoixClasse.class, "/vues/choixClasse.fxml");
                registrar.registerView(VueJeu.class, "/vues/jeu.fxml");
                registrar.registerView(VueRacine.class, "/vues/racine.fxml");
                registrar.registerStylesheet("/styles/dev.css");
                registrar.registerFragment(FragmentClass.class, "/fragments/fragmentClass.fxml");
        }

}
