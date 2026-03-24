package jeu_de_bosses.frontal.fragments;

import ca.ntro.app.frontend.ViewFragmentFx;
import javafx.scene.control.Label;
import javafx.fxml.FXML;

public class FragmentClass extends ViewFragmentFx{
    @FXML private Label labelNom;
    @FXML private Label labelNiveau;
    @FXML private Label labelHp;
    @FXML private Label labelStr;
    @FXML private Label labelEnd;
    @FXML private Label labelAgl;

    @Override
    public void initialize() {
    }

    public void afficherNom(String nom) {
        labelNom.setText(nom);
    }

    public void afficherNiveau(int niveau) {
        labelNiveau.setText("Niv. " + niveau);
    }

    public void afficherStats(int hp, int str, int end, int agl) {
        labelHp.setText(String.valueOf(hp));
        labelStr.setText(String.valueOf(str));
        labelEnd.setText(String.valueOf(end));
        labelAgl.setText(String.valueOf(agl));
    }
}
//