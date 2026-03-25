package jeu_de_bosses.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.paint.Color;
import javafx.scene.canvas.GraphicsContext;

public class Terrain2d extends Object2dFx {

    public Terrain2d() {
        super();
        setTopLeftX(0);
        setTopLeftY(0);
    }

    @Override
    public void drawOnWorld(GraphicsContext gc) {
        gc.setFill(Color.BLACK);
        gc.fillRect(getTopLeftX(), getTopLeftY(), getWidth(), getHeight());
    }

    @Override
    public void onAddedToWorld() {
        setWidth(getWorldWidth());
        setHeight(getWorldHeight());
    }

    @Override
    protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
        return false;
    }

    @Override
    public void onTimePasses(double secondsElapsed) {
        super.onTimePasses(secondsElapsed);
    }
}
