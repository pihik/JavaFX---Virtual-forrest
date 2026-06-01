package application;
	
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Krik extends Rastlina
{
	double imageValX = imgX / 1.5;	//Set image scale
	double imageValY = imgY / 1.5;
	
	public Krik(int canvasX, int canvasY)
	{
		super(canvasX, canvasY);
		
		DrawImage();
	}
	@Override
	protected void DrawImage()
	{
		gc.clearRect(0, 0, getWidth(), getHeight());
		
		double sizeDecoy = (maxSize - currentSize) * imageValX/10;
		
		gc.setFill(Color.rgb(45, 92, 40));
		gc.fillOval(0 + sizeDecoy/2, 0 + sizeDecoy/2, imageValX - sizeDecoy, imageValY - sizeDecoy);
	}
}