package com.fourdots.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        GameView gameView = new GameView();

        Scene scene = new Scene(gameView, 900, 750);

        stage.setTitle("Four Dots AI — Ultimate Edition");
        stage.setScene(scene);

        stage.setMinWidth(750);
        stage.setMinHeight(650);

        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}