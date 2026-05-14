package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BarreVie extends Object2dFx {

    private Joueur joueur;
    private Boss boss;

    public BarreVie(Joueur j, Boss b) {
        joueur = j;
        boss = b;
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {// ======================
        // HP JOUEUR
        // ======================
        gc.setFill(Color.WHITE);
        gc.fillRect(20, 20, 200, 20);

        if (joueur.estInvincible()) {
            gc.setFill(Color.GRAY);
        } else {
            gc.setFill(Color.LIMEGREEN);
        }
        gc.fillRect(
                20,
                20,
                joueur.getHp() * 2,
                20);

        // ======================
        // HP BOSS
        // ======================

        gc.setFill(Color.WHITE);
        gc.fillRect(250, 20, 300, 25);

        if (boss.estInvincible()) {
            gc.setFill(Color.GRAY);
        } else {
            gc.setFill(Color.RED);
        }
        gc.fillRect(
                250,
                20,
                boss.getHp() * 3,
                25);
    }

    @Override
    public void onAddedToWorld() {
    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
        return false;
    }

}
