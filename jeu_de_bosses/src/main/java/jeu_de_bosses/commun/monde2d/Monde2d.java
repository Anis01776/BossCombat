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
            // System.out.println("Collision !");
            if (!joueur.estInvincible()) {
                joueur.reduireHpJoueur(boss.getDMG());
                joueur.joueurInvincible();
            }
            if (joueur.getHp() <= 0) {
                removeObject2d("joueur");
            }
        }
        if (joueur.attaqueTouche(boss)) {
            System.out.println("Boss touché !");
            boss.reduireHpBoss(joueur.getDmg());
            if (boss.getHp() <= 0) {
                removeObject2d("boss");
            }
        }
    }
}
