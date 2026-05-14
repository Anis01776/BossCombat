package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Boss extends Object2dFx {
    private double pause;
    private int hp = 100;
    private int dmg = 10;
    private double invincible = 0;

    public Boss() {
        super();
        setWidth(40);
        setHeight(40);
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {
        double x = getTopLeftX();
        double y = getTopLeftY();
        Image imageBoss = new Image(getClass().getResourceAsStream("/images/boss.png"));
        gc.drawImage(imageBoss, x, y, getWidth(), getHeight());
        gc.setStroke(Color.RED);
        gc.strokeRect(
                getTopLeftX(),
                getTopLeftY(),
                getWidth(),
                getHeight());
    }

    @Override
    public void onAddedToWorld() {
        ajouterBoss();
    }

    private void ajouterBoss() {
        setTopLeftX(200);
        setTopLeftY(getWorldHeight() - getHeight());
        setSpeedX(0);
        setSpeedY(0);
    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
        return false;
    }

    @Override
    public void onTimePasses(double secondsElapsed) {
        super.onTimePasses(secondsElapsed);
        mouvementBoss(secondsElapsed);
        if (atteintLimiteDroit() || atteintLimiteGauche()) {
            ajouterBoss();
            mouvementBoss(secondsElapsed);
        }
        if (estInvincible()) {
            invincible -= secondsElapsed;
        }
    }

    private boolean atteintLimiteDroit() {
        return getTopLeftX() + getWidth() > getWorldWidth();
    }

    private boolean atteintLimiteGauche() {
        return getTopLeftX() < 0;
    }

    private void mouvementBoss(double secondsElapsed) {
        pause -= secondsElapsed;
        if (pause <= 0) {
            int mouv = (int) (Math.random() * 3);
            switch (mouv) {
                case 0:
                    setSpeedX(100);
                    break;
                case 1:
                    setSpeedX(-100);
                    break;
                case 2:
                    setSpeedX(0);
                    break;
            }
            pause = Math.random() * 2;
        }
    }

    public void reduireHpBoss(int degat) {
        hp -= degat;
    }

    public int getHp() {
        return hp;
    }

    public int getDMG() {
        return dmg;
    }

    public void bossInvincible() {
        invincible = 5;
    }

    public boolean estInvincible() {
        return invincible > 0;
    }
}
