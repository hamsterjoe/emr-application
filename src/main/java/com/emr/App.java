package com.emr;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    private static Scene scene;

    // scene and stage used to display the GUI
    @Override
    public void start(Stage stage) throws IOException {
        scene = new Scene(loadFXML("Log In 2"));
        stage.initStyle(StageStyle.UNDECORATED); //Removes the border around the Stage
        stage.setScene(scene);
        stage.show();
    }

    // used to change the scene
    protected static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
    }

    // used to load the FXML file
    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    // main method
    public static void main(String[] args) {
        launch();
    }
}