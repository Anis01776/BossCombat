package depart.commun.monde2d;

import ca.ntro.app.fx.controls.World2dMouseEventFx;
import ca.ntro.app.world2d.Object2dFx;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

public class Balle2d extends Object2dFx {

	private static final double CONST_A = 900;
	private static final double CONST_B = 0.8;

	private Palette2d paletteGauche;
	private Palette2d paletteDroite;

	public Balle2d() {
		super();

		setWidth(20);
		setHeight(20);

		setAccelerationY(CONST_A);
	}

	public Balle2d(Palette2d paletteGauche, Palette2d paletteDroite) {
		super();

		this.paletteGauche = paletteGauche;
		this.paletteDroite = paletteDroite;

		setWidth(20);
		setHeight(20);
	}

	@Override
	public void onAddedToWorld() {
		lancerBalle();
	}

	@Override
	protected boolean onMouseEvent(World2dMouseEventFx mouseEvent) {
		return false;
	}

	@Override
	public void onTimePasses(double secondsElapsed) {
		super.onTimePasses(secondsElapsed);

		if (balleFrappeMurGauche()) {

			lancerBalle();

		} else if (balleFrappeMurDroit()) {

			lancerBalle();

		} else if (balleFrappePalette(paletteGauche)) {

			balleRebondiSurPalette(paletteGauche);

		} else if (balleFrappePalette(paletteDroite)) {

			balleRebondiSurPalette(paletteDroite);

		} else if (balleFrappePlafond()) {

			balleRebondiSurPlafond();

		} else if (balleFrappePlancher()) {

			balleRebondiSurPlancher();
		}

	}

	private void balleRebondiSurPlancher() {
		setTopLeftY(getWorldHeight() - getHeight());
		setSpeedY(-1 * getSpeedY());
	}

	private boolean balleFrappePlancher() {
		return getTopLeftY() + getHeight() > getWorldHeight();
	}

	private void balleRebondiSurPlafond() {
		setTopLeftY(0);
		setSpeedY(-1 * getSpeedY());
	}

	private boolean balleFrappePlafond() {
		return getTopLeftY() < 0;
	}

	private void balleRebondiSurPalette(Palette2d palette) {
		if (palette == paletteGauche) {

			setTopLeftX(palette.getTopLeftX() + palette.getWidth());

		} else {

			setTopLeftX(palette.getTopLeftX() - getWidth());
		}

		setSpeedX(-1 * getSpeedX());
	}

	private boolean balleFrappePalette(Palette2d palette) {
		return collidesWith(palette);
	}

	private boolean balleFrappeMurDroit() {
		return getTopLeftX() + getWidth() > getWorldWidth();
	}

	private boolean balleFrappeMurGauche() {
		return getTopLeftX() < 0;
	}

	@Override
	public void drawOnWorld(GraphicsContext gc) {
		gc.setFill(Color.BROWN);

		gc.fillArc(getTopLeftX(),
				getTopLeftY(),
				getWidth(),
				getHeight(),
				0,
				360,
				ArcType.CHORD);
	}

	private void lancerBalle() {
		setTopLeftX(30);
		setTopLeftY(30);

		setSpeedX(200);
		setSpeedY(150);
	}
}
