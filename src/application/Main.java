package application;
	
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.control.Button;

import java.io.IOException;


public class Main extends Application {
	@Override
	public void start(Stage primaryStage) {
		
		int sceneX = 500;
		int sceneY = 500;
		
		Group root = new Group();
		Scene scene = new Scene(root, sceneX, sceneY);
		
		Button b1 = new Button("Strom");
		Button b2 = new Button("Kvet");
		Button b3 = new Button("Krik");
		
		VBox buttons = new VBox();
		
		buttons.getChildren().addAll(b1, b2, b3);
		root.getChildren().add(buttons);
		
		b1.setOnAction(evt -> AddStrom(sceneX, sceneY, root));
		b2.setOnAction(evt -> AddKvet(sceneX, sceneY, root));
		b3.setOnAction(evt -> AddKrik(sceneX, sceneY, root));
		
		primaryStage.setScene(scene);
		primaryStage.show();
	}
	
	void AddStrom(int sceneX, int sceneY, Group root)
	{
		Strom newStrom = new Strom(sceneX, sceneY);
		root.getChildren().add(newStrom);
	}
	void AddKvet(int sceneX, int sceneY, Group root)
	{
		Kvet newKvet = new Kvet(sceneX, sceneY);
		root.getChildren().add(newKvet);
	}
	void AddKrik(int sceneX, int sceneY, Group root)
	{
		Krik newKrik = new Krik(sceneX, sceneY);
		root.getChildren().add(newKrik);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}