package jeu_de_bosses.frontal.donnees;

import jeu_de_bosses.commun.enums.ActionJoueur;
import jeu_de_bosses.commun.monde2d.Monde2d;
import jeu_de_bosses.frontal.vues.VueJeu;

public class DonneesVueJeu {
    private Monde2d monde2d = new Monde2d();

    public void mettreAJourTemps(double temps){
        monde2d.onTimePasses(temps);
    }

    public void afficherMonde(VueJeu vueJeu){
        vueJeu.dessinerMonde(monde2d);
    }
    public void bougerJoueur(ActionJoueur actionJoueur){
        monde2d.bougerJoueur(actionJoueur);
    }
}
