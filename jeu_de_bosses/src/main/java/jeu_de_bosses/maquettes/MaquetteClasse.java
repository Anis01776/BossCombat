package jeu_de_bosses.maquettes;

import java.util.List;

import ca.ntro.app.Ntro;

public class MaquetteClasse {
    private static String nomClasse;

    public static String nomClasse() {
        List<String> classes = List.of(
                "Guerrier", "Mage", "Archer",
                "Paladin", "Voleur", "Druide");
        nomClasse = Ntro.random().choice(classes);
        return nomClasse;
    }

    public static int statAuHasard() {
        return 1 + Ntro.random().nextInt(99 - 1);
    }
}
