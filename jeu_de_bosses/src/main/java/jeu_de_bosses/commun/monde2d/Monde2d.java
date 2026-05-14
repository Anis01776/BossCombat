package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.World2dFx;
import jeu_de_bosses.commun.enums.ActionJoueur;

public class Monde2d extends World2dFx {

    Joueur joueur = new Joueur();
    Boss boss = new Boss();

    public Monde2d() {
        super();
        addObject2d("joueur", 2, joueur);
        addObject2d("boss", 2, boss);
        addObject2d("terrain", 1, new Terrain2d());
        addObject2d("barreHp", 3, new BarreVie(joueur, boss));
    }

    @Override
    protected void onMouseEventNotConsumed(World2dMouseEventFx mouseEvent) {
    }

    public void bougerJoueur(ActionJoueur actionJoueur) {
        joueur.bouger(actionJoueur);
    }

    @Override
    public void onTimePasses(double secondsElapsed) {
        super.onTimePasses(secondsElapsed);

        if (joueur.collisionAvec(boss)) {
            if (!joueur.estInvincible()) {
                joueur.reduireHpJoueur(boss.getDMG());
                joueur.joueurInvincible();
                System.out.println("joueur hp : " + joueur.getHp());
            }
            if (joueur.getHp() <= 0) {
                removeObject2d("joueur");
            }
        }
        if (joueur.attaqueTouche(boss)) {
            if (!boss.estInvincible()) {
                boss.reduireHpBoss(joueur.getDmg());
                boss.bossInvincible();
                System.out.println("boss hp : " + boss.getHp());
            }
            if (boss.getHp() <= 0) {
                removeObject2d("boss");
            }
        }
    }
}
