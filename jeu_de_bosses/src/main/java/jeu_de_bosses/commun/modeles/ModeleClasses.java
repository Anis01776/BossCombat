package jeu_de_bosses.commun.modeles;

import java.util.ArrayList;
import java.util.List;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.WatchJson;
import ca.ntro.app.models.WriteObjectGraph;
import jeu_de_bosses.commun.valeurs.ValeurClasses;
import jeu_de_bosses.frontal.vues.VueMenu;

public class ModeleClasses implements Model, WatchJson, WriteObjectGraph {
    private String nomJoueur;
    private int idClasse;
    private List<ValeurClasses> stats = new ArrayList<>();

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Voici les classes possibles");
        builder.append(System.lineSeparator());
        for (ValeurClasses classe : stats) {
            builder.append("  ");
            builder.append(classe.toString());
            builder.append(System.lineSeparator());
        }
        return builder.toString();
    }
}
