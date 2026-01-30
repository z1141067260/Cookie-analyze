package com.analyze.cookie;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.io.IOException;

public class HelloApplication extends Application {

    private static Stage primaryStage;

    private static Scene primaryScene;
    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("index.fxml"));
        primaryScene = new Scene(fxmlLoader.load(), 480, 440);
        stage.setTitle("Hello!");
        stage.setScene(primaryScene);

        stage.show();
        primaryStage.setOnCloseRequest(event -> {
            System.out.print("监听到窗口关闭");
        });
    }

    public static void main(String[] args) {
        launch();
    }

    public static void show() {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("ce.fxml"));

    }
}