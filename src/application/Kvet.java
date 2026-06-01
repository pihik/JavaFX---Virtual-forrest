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

public class Kvet extends Rastlina
{
	double imageValX = imgX / 2;	//Set image scale
	double imageValY = imgY / 2;
	
	public Kvet(int canvasX, int canvasY)
	{
		super(canvasX, canvasY);
		
		DrawImage();
	}
	@Override
	protected void DrawImage()
	{
		gc.clearRect(0, 0, getWidth(), getHeight());
		
		double sizeDecoy = (maxSize - currentSize) * imageValX/10;

		gc.setFill(Color.TOMATO);
		gc.fillOval(0 + sizeDecoy/2, 0 + sizeDecoy/2, imageValX - sizeDecoy, imageValY - sizeDecoy);
		
		double endMiddleValueX = imageValX/4 - sizeDecoy;
		double endMiddleValueY = imageValY/4 - sizeDecoy;
		double startMiddleValueX = (imageValX/2) - (endMiddleValueX/2);
		double startMiddleValueY = (imageValY/2) - (endMiddleValueY/2);

		gc.setFill(Color.YELLOW);
		gc.fillOval(startMiddleValueX, startMiddleValueY, endMiddleValueX, endMiddleValueY);
	}
}