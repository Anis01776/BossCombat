package jeu_de_bosses.commun.valeurs;

import ca.ntro.app.models.Model;
import ca.ntro.app.models.ModelValue;

public class ValeurClasses implements ModelValue {
    private String nomClasse;
    private int hp;
    private int str;
    private int end;
    private int agl;
    private int lvl;

    @Override
    public String toString() {
        return nomClasse + "\n Hp : " + hp + "\n Force : " + str + "\n Endurence : "
                + end + "\n Agilite : " + agl + "\n niveau : " + lvl;
    }
}
