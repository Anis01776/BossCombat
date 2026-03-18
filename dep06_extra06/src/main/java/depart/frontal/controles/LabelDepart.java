package depart.frontal.controles;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.util.Duration;

public class LabelDepart extends Label {
	
	private String oldValue = null;
	
	private Timeline attrA = new Timeline();
	
	public LabelDepart() {
		super();

		attrA.getKeyFrames().add(new KeyFrame(new Duration(0), new KeyValue(this.scaleXProperty(), 1.0)));
		attrA.getKeyFrames().add(new KeyFrame(new Duration(0), new KeyValue(this.scaleYProperty(), 1.0)));
		attrA.getKeyFrames().add(new KeyFrame(new Duration(150), new KeyValue(this.scaleXProperty(), 0.0)));
		attrA.getKeyFrames().add(new KeyFrame(new Duration(150), new KeyValue(this.scaleYProperty(), 0.0)));
		attrA.getKeyFrames().add(new KeyFrame(new Duration(300), new KeyValue(this.scaleXProperty(), 1.0)));
		attrA.getKeyFrames().add(new KeyFrame(new Duration(300), new KeyValue(this.scaleYProperty(), 1.0)));
	}
	
	public void setValue(String value) {
		setText(value);

		if(oldValue != null
				&& !oldValue.equals(value)) {
			
			attrA.playFromStart();
		}
		
		oldValue = value;
	}

}
