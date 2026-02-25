package jeu_de_bosses.commun.valeurs;

import ca.ntro.app.models.ModelValue;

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

    @Override
    public String toString() {
        return nomClasse + "\n Hp : " + hp + "\n Force : " + str + "\n Endurence : "
                + end + "\n Agilite : " + agl + "\n niveau : " + lvl;
    }
}
