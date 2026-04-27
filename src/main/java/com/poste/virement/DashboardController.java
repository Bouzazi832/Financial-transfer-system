package com.poste.virement;
import com.poste.virement.entity.DbConnection;
import javafx.animation.RotateTransition;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.util.Objects;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    private Button btnBank;

    @FXML
    private Button btnDashboard;

    @FXML
    private Button btnList;

    @FXML
    private Button btnVirSal;
    @FXML
    private Button btnPackages;
    @FXML
    private Button btnVirAuto;

    @FXML
    private Button btnPoste;

    @FXML
    private Button btnSettings;

    @FXML
    private Button btnSignout;

    @FXML
    private AnchorPane content;

    @FXML
    private ImageView notificationIcon;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    @FXML
    public void notifClicked(MouseEvent event) {


    }

    @FXML
    void SignOut(MouseEvent event) {

    }

    @FXML
    void bankTransfer(MouseEvent event) {

    }
    @FXML
    void submit(ActionEvent event){

    }

    @FXML
    void dashboard(MouseEvent event) {

    }

    @FXML
    void handleClicks(ActionEvent event) {
        Button btn = (Button) event.getTarget();
        ObservableList<Node> childrenUnmodifiable = btn.getParent().getChildrenUnmodifiable();
        childrenUnmodifiable.forEach((bt)->{
            bt.getStyleClass().removeAll("btnSelected");
        });
        btn.getStyleClass().add("btnSelected");
    }
    @FXML
    void virAuto(MouseEvent event) {
        try {
            FXMLLoader loader= new FXMLLoader(getClass().getResource("virAuto.fxml"));
            AnchorPane view = loader.load();
            content.getChildren().removeAll();
            content.getChildren().setAll(view);
            virAuto vr=loader.getController();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    @FXML
    void listTransfer(MouseEvent event) {
        try {
            FXMLLoader loader= new FXMLLoader(getClass().getResource("listeVirm.fxml"));
            AnchorPane view = loader.load();
            content.getChildren().removeAll();
            content.getChildren().setAll(view);
            ListeFileVir listeFileVir=loader.getController();
        } catch (IOException ex) {
            ex.printStackTrace();
        }

    }

    @FXML
    void packages(MouseEvent event) {

    }

    @FXML
    void posteTransfer(MouseEvent event) {
        try {
            FXMLLoader loader= new FXMLLoader(getClass().getResource("posteTransfer.fxml"));
            AnchorPane view = loader.load();
            content.getChildren().removeAll();
            content.getChildren().setAll(view);
            PosteTransferController posteTransfercontroller=loader.getController();
            posteTransfercontroller.setImageView(notificationIcon);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    @FXML
    void VirSal(MouseEvent event) {
        try {
            FXMLLoader loader= new FXMLLoader(getClass().getResource("VirSal.fxml"));
            AnchorPane view = loader.load();
            content.getChildren().removeAll();
            content.getChildren().setAll(view);
            VirSalController virSalController=loader.getController();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    @FXML
    void settings(MouseEvent event) {

    }


}

