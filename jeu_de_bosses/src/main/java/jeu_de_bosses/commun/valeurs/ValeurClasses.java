package jeu_de_bosses.commun.valeurs;

import ca.ntro.app.models.ModelValue;
import jeu_de_bosses.frontal.fragments.FragmentClass;

public class ValeurClasses implements ModelValue {
    private String nomClasse;

    private int idClasse;
    private int hp;
    private int str;
    private int end;
    private int agl;
    private int lvl;

    public ValeurClasses(int idClasse, String nomClasse, int hp, int str, int end, int agl, int lvl) {
        this.idClasse = idClasse;
        this.nomClasse = nomClasse;
        this.hp = hp;
        this.str = str;
        this.end = end;
        this.agl = agl;
        this.lvl = lvl;
    }

    public int getIdClasse() {
        return idClasse;
    }

    
    public void afficherDans(FragmentClass fragment) {
    fragment.afficherNom(nomClasse);
    fragment.afficherNiveau(lvl);
    fragment.afficherStats(hp, str, end, agl);
}
}
