package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.paint.Color;
import jeu_de_bosses.commun.enums.ActionJoueur;
import javafx.scene.canvas.GraphicsContext;

public class Joueur extends Object2dFx {

    public Joueur() {
        super();
        setWidth(20);
        setHeight(20);
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {
        double x = getTopLeftX();
        double y = getTopLeftY();

        // Cape
        gc.setFill(Color.web("#6b0000"));
        gc.fillRect(x - 2, y + 6, 4, 8);

        // Torse
        gc.setFill(Color.web("#3d3d3d"));
        gc.fillRect(x - 3, y + 6, 6, 6);

        // Tête / heaume
        gc.fillRect(x - 2, y + 1, 5, 5);

        // Visière
        gc.setFill(Color.web("#1a1a1a"));
        gc.fillRect(x - 2, y + 3, 5, 2);

        // Oeil doré
        gc.setFill(Color.web("#c8a000"));
        gc.fillRect(x - 1, y + 3, 2, 1);

        // Jambes
        gc.setFill(Color.web("#3d3d3d"));
        gc.fillRect(x - 3, y + 12, 2, 5);
        gc.fillRect(x + 1, y + 12, 2, 5);

        // Épée
        gc.setFill(Color.web("#aaaaaa"));
        gc.fillRect(x + 4, y + 2, 1, 10);

        // Bouclier
        gc.setFill(Color.web("#2a2a2a"));
        gc.fillRect(x - 5, y + 6, 2, 4);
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
        super.onTimePasses(secondsElapsed);

        if (atteintLimiteDroit()) {
            ajouterJoueur();
        } else if (atteintLimiteGauche()) {
            ajouterJoueur();
        }
    }

    public void bouger(ActionJoueur actionJoueur) {
        if (actionJoueur == ActionJoueur.AVENCER) {
            setSpeedX(50);
        } else if (actionJoueur == ActionJoueur.RECULER) {
            setSpeedX(-50);
        } else {
            setSpeedX(0);
        }
    }
}
