package jeu_de_bosses.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import jeu_de_bosses.commun.valeurs.ValeurClasses;
import jeu_de_bosses.frontal.vues.VueChoixClasse;
import jeu_de_bosses.frontal.vues.VueMenu;

public class ModeleClasses implements Model, WatchJson, WriteObjectGraph {
    private String nomJoueur;
    private int idJoueur;
    private int idClasse = 0;
    private List<ValeurClasses> stats = new ArrayList<>();

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append(nomJoueur + " Voici les classes possibles");
        builder.append(System.lineSeparator());
        for (ValeurClasses classe : stats) {
            builder.append("  ");
            builder.append(classe.toString());
            builder.append(System.lineSeparator());
        }
        return builder.toString();
    }

    public void mettreAJourVue(VueChoixClasse vueChoixClasse) {
        vueChoixClasse.afficherClasses(this.toString());
    }

    public void ajouter(String nomClasse, int hp, int str, int end, int agl, int lvl) {
        stats.add(new ValeurClasses(String.valueOf(idClasse++), nomClasse, hp, str, end, agl, lvl));
    }
}
