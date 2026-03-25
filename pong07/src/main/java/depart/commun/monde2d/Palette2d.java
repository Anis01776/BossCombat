package depart.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import depart.commun.enums.ActionJoueur;
import depart.commun.enums.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Palette2d extends Object2dFx {

    private Position position;

    public Palette2d(Position position) {
        super();
        this.position = position;
        setWidth(20);
        setHeight(100);
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {
        gc.setFill(Color.BLACK);

        gc.fillRect(getTopLeftX(),
                getTopLeftY(),
                getWidth(),
                getHeight());
    }

    @Override
    public void onAddedToWorld() {
        if (position == Position.GAUCHE) {

            setTopLeftX(10);

        } else {

            setTopLeftX(getWorldWidth() - getWidth() - 10);
        }

        setTopLeftY(getWorldHeight() / 2 - getHeight() / 2);
    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {

        return false;
    }

    public void bouger(ActionJoueur actionJoueur) {
        if (actionJoueur == ActionJoueur.MONTER) {

            setSpeedY(-200);

        } else if (actionJoueur == ActionJoueur.DESCENDRE) {

            setSpeedY(+200);

        } else {

            setSpeedY(0);
        }
    }

}
