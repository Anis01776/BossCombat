package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import jeu_de_bosses.commun.enums.ActionJoueur;//
import javafx.scene.canvas.GraphicsContext;

public class Joueur extends Object2dFx {
    private int hp = 100;
    private final int dmg = 10;
    private boolean saute = false;
    private boolean attaque = false;
    private double tempsAttaque = 0;
    private boolean regardeDroite = true;
    private double coolDownAttaque = 0;
    private double invincible = 0;

    public Joueur() {
        super();
        setWidth(20);
        setHeight(20);
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {
        double x = getTopLeftX();
        double y = getTopLeftY();
        Image imageHero = new Image(getClass().getResourceAsStream("/images/hero.png"));
        gc.drawImage(imageHero, x, y, getWidth(), getHeight());
        gc.setStroke(Color.RED);
        gc.strokeRect(
                getTopLeftX(),
                getTopLeftY(),
                getWidth(),
                getHeight());
        if (attaque) {
            double attaqueX;
            if (regardeDroite) {
                attaqueX = getTopLeftX() + getWidth();
            } else {
                attaqueX = getTopLeftX() - 40;
            }
            gc.setStroke(Color.ORANGE);
            gc.strokeRect(
                    attaqueX,
                    getTopLeftY() + getHeight() / 2 - 10,
                    40,
                    20);
        }
    }

    @Override
    public void onAddedToWorld() {
        ajouterJoueur();
    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
        return false;
    }

    private void ajouterJoueur() {
        setTopLeftX(getWorldWidth() / 2);
        setTopLeftY(getWorldHeight() - getHeight());

        setSpeedX(0);
        setSpeedY(0);
    }

    private boolean atteintLimiteDroit() {
        return getTopLeftX() + getWidth() > getWorldWidth();
    }

    private boolean atteintLimiteGauche() {
        return getTopLeftX() < 0;
    }

    @Override
    public void onTimePasses(double secondsElapsed) {
        appliquerGravite(secondsElapsed);
        super.onTimePasses(secondsElapsed);
        verifieSol();
        if (atteintLimiteDroit() || atteintLimiteGauche()) {
            ajouterJoueur();
        }
        if (attaque) {
            tempsAttaque -= secondsElapsed;
            if (tempsAttaque <= 0) {
                attaque = false;
                coolDownAttaque = 2;
            }
        }
        if (estInvincible()) {
            invincible -= secondsElapsed;
        }else{
            System.out.println("EstPlusInvincible");
        }
        coolDownAttaque -= secondsElapsed;
    }

    public void verifieSol() {
        if (getTopLeftY() >= getWorldHeight() - getHeight()) {
            setTopLeftY(getWorldHeight() - getHeight());
            setSpeedY(0);
            saute = false;
        }
    }

    public boolean estAuSol() {
        return getTopLeftY() >= getWorldHeight() - getHeight();
    }

    private void appliquerGravite(double secondsElapsed) {
        if (!estAuSol()) {
            double vitesse = getSpeedY() + 500 * secondsElapsed;
            setSpeedY(vitesse);
        }
    }

    public void bouger(ActionJoueur actionJoueur) {

        switch (actionJoueur) {
            case AVENCER:
                setSpeedX(100);
                regardeDroite = true;
                break;
            case RECULER:
                setSpeedX(-100);
                regardeDroite = false;
                break;
            case SAUTER:
                if (!saute) {
                    setSpeedY(-250);
                    saute = true;
                }
                break;
            case ARRETER:
                setSpeedX(0);
                break;
            case ATTAQUER:
                // System.out.println("Space detected");
                // System.out.println("attaque = " + attaque);
                // System.out.println("coolDownAttaque = " + coolDownAttaque);
                if (!attaque && coolDownAttaque <= 0) {
                    // System.out.println("can attack");
                    attaque = true;
                    tempsAttaque = 0.2;
                }
                break;
        }
    }

    public boolean collisionAvec(Boss boss) {
        return getTopLeftX() < boss.getTopLeftX() + boss.getWidth() &&
                getTopLeftX() + getWidth() > boss.getTopLeftX() &&
                getTopLeftY() < boss.getTopLeftY() + boss.getHeight() &&
                getTopLeftY() + getHeight() > boss.getTopLeftY();
    }

    public boolean attaqueTouche(Boss boss) {
        if (!attaque && coolDownAttaque <= 0)
            return false;
        double attaqueX;
        if (regardeDroite) {
            attaqueX = getTopLeftX() + getWidth();
        } else {
            attaqueX = getTopLeftX() - 40;
        }
        double attaqueY = getTopLeftY() + getHeight() / 2 - 10;
        double attaqueWidth = 40;
        double attaqueHeight = 20;
        return attaqueX < boss.getTopLeftX() + boss.getWidth() &&
                attaqueX + attaqueWidth > boss.getTopLeftX() &&
                attaqueY < boss.getTopLeftY() + boss.getHeight() &&
                attaqueY + attaqueHeight > boss.getTopLeftY();
    }

    public void reduireHpJoueur(int degat) {
        hp -= degat;
    }

    public int getHp() {

        return hp;
    }

    public int getDmg() {

        return dmg;
    }

    public void joueurInvincible() {
        invincible = 3;
        System.out.println("Invincible");
        System.out.println(hp);
    }

    public boolean estInvincible() {
        return invincible > 0;
    }
}
