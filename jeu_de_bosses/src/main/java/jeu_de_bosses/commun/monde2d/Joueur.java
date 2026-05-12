package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import jeu_de_bosses.commun.enums.ActionJoueur;//
import javafx.scene.canvas.GraphicsContext;

public class Joueur extends Object2dFx {
    private boolean saute = false;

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
                break;
            case RECULER:
                setSpeedX(-100);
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
        }
    }

    public boolean collisionAvec(Boss boss) {
        return getTopLeftX() < boss.getTopLeftX() + boss.getWidth() &&
                getTopLeftX() + getWidth() > boss.getTopLeftX() &&
                getTopLeftY() < boss.getTopLeftY() + boss.getHeight() &&
                getTopLeftY() + getHeight() > boss.getTopLeftY();
    }

}
