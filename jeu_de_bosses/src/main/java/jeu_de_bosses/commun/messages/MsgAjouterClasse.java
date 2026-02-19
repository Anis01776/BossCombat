package jeu_de_bosses.commun.messages;

import ca.ntro.app.messages.Message;
import jeu_de_bosses.commun.modeles.ModeleClasses;

public class MsgAjouterClasse extends Message<MsgAjouterClasse> {
    private String nomClasse;
    private int hp;
    private int str;
    private int end;
    private int agl;
    private int lvl;

    public MsgAjouterClasse setNomClasse(String nomClasse) {
        this.nomClasse = nomClasse;
        return this;
    }

    public MsgAjouterClasse setHp(int hp) {
        this.hp = hp;
        return this;
    }

    public MsgAjouterClasse setStr(int str) {
        this.str = str;
        return this;
    }

    public MsgAjouterClasse setEnd(int end) {
        this.end = end;
        return this;
    }

    public MsgAjouterClasse setAgl(int agl) {
        this.agl = agl;
        return this;
    }

    public MsgAjouterClasse setLvl(int lvl) {
        this.lvl = lvl;
        return this;
    }

    public void Ajouter(ModeleClasses modele) {
        modele.ajouter(nomClasse, hp, str, end, agl, lvl);
    }
}
