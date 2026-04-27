package com.poste.virement;

import com.poste.virement.entity.DbConnection;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;


public class MainApp extends Application {
    public static final String numPost="1049";
    public static final String nomPost="farhat hached";

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MainApp.class.getResource("dashboard-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setScene(scene);
        Image image=new Image("file:src/main/resources/com/poste/virement/images/poste_logo.jpg");
        stage.getIcons().add(image);
        stage.setTitle("Poste Tunisie");
        //set stage borderless
        //stage.initStyle(StageStyle.UNDECORATED);
      //stage.setMaximized(true);
        //stage.sizeToScene();
        stage.setResizable(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch();

    }
}
