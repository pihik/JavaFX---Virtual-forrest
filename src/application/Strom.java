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

public class Strom extends Rastlina
{
	public Strom(int canvasX, int canvasY)
	{
		super(canvasX, canvasY);
		
		DrawImage();
	}
	@Override
	protected void DrawImage()
	{
		gc.clearRect(0, 0, getWidth(), getHeight());
		gc.setFill(Color.GREEN);
		
		double sizeDecoy = (maxSize - currentSize) * imgX/10;
		
		double[] pointsX = { imgX/2 , 0 + sizeDecoy, imgX - sizeDecoy };
		double[] pointsY = { 0 + sizeDecoy * 2, imgY, imgY};	
		
		int pointsNum = 3;
		
		gc.strokePolygon(pointsX, pointsY, pointsNum);
		gc.fillPolygon(pointsX, pointsY, pointsNum);
	}
}