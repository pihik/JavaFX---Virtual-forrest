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


public abstract class Rastlina extends Canvas {

	protected int imgX, imgY;
	protected int maxSize = 5;
	protected int currentSize = 1;
	
	GraphicsContext gc;
	
	public Rastlina(int canvasX, int canvasY)
	{
		super(canvasX/20, canvasY/20);
		RandomPosition(canvasX, canvasY);

		imgX = canvasX/20;
		imgY = canvasY/20;

		gc = getGraphicsContext2D();
		TimeHandling();
	}
	void TimeHandling()
	{
		Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), evt -> SizeChange()));
		timeline.setCycleCount(Animation.INDEFINITE);
		timeline.play();
	}
	void RandomPosition(int layoutX, int layoutY)
	{
		int randomX = (int)(Math.random() * layoutX); 
		int randomY = (int)(Math.random() * layoutY);

		setLayoutX(randomX);
		setLayoutY(randomY);
	}
	void SizeChange()
	{
		if (currentSize >= maxSize) { currentSize = 1; }
		else 						{ currentSize++; }
		DrawImage();
	}
	protected abstract void DrawImage();
}