package com.poste.virement;


import com.poste.virement.entity.DbConnection;
import javafx.animation.RotateTransition;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.util.Duration;


import java.net.URL;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;

public class PosteTransferController implements Initializable {

    @FXML
    private TextField montantDonneur;

    @FXML
    private TextField nomPrenomBenefice;

    @FXML
    private TextField nomPrenomDonneur;

    @FXML
    private TextField numCompteBenefice;

    @FXML
    private TextField ripDonneur;

    @FXML
    private TextField referenceDonneur;

    @FXML
    private Label invalidAmount;

    @FXML
    private Label invalidName;

    @FXML
    private Label invalidNum;

    @FXML
    private Label invalidReference;

    @FXML
    private Label invalidNameBenefice;

    @FXML
    private Label invalidNumBenefice;

    @FXML
    private Button btnValider;

    @FXML
    private CheckBox rib;

    @FXML
    private CheckBox rip;

    @FXML
    private Pane notifPane;

    private Connection conn;
    private ImageView bell;
    private ImageView close;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.conn= DbConnection.getConnection();
    }

    public void setImageView(ImageView notificationBell){
        bell=notificationBell;
    }


    @FXML
    void validateAmountDonneur(KeyEvent  event) {
        String regEx = "^[0-9]+(\\.[0-9]+)?$";
        if(montantDonneur.getText().equals("") || !montantDonneur.getText().matches(regEx) || Double.parseDouble(montantDonneur.getText()) <=0 ){
            montantDonneur.getStyleClass().add("error");
            invalidAmount.setOpacity(1);

        }else{
            montantDonneur.getStyleClass().removeAll("error");
            invalidAmount.setOpacity(0);
        }
    }

    @FXML
    void validateNomDonneur(KeyEvent  event) {
        String regEx = "^[a-zA-Z][a-zA-Z .,'-]*$";
        if(nomPrenomDonneur.getText().equals("") || !nomPrenomDonneur.getText().matches(regEx)){
            nomPrenomDonneur.getStyleClass().add("error");
            invalidName.setOpacity(1);

        }else{
            nomPrenomDonneur.getStyleClass().removeAll("error");
            invalidName.setOpacity(0);
        }
    }

    @FXML
    void validateNumDonneur(KeyEvent event) {
        String regEx = "^[0-9]{7}$";
        if(ripDonneur.getText().equals("") || ripDonneur.getText().equals(numCompteBenefice.getText()) || !ripDonneur.getText().matches(regEx)){
            ripDonneur.getStyleClass().add("error");
            invalidNum.setOpacity(1);
        }else{
            ripDonneur.getStyleClass().removeAll("error");
            invalidNum.setOpacity(0);
            if(ripDonneur.getText().length()==7){
                String sql = "select cl.nom,cl.prenom from client cl , compte cp where cl.cin=cp.cin and cp.rip=? ";
                String nomprenom="";
                try {
                    PreparedStatement ps = conn.prepareStatement(sql);
                    ps.setString(1, ripDonneur.getText());
                    ResultSet res = ps.executeQuery();
                    while(res.next()){
                        nomprenom+=res.getString(1)+" "+res.getString(2);
                    }
                    nomPrenomDonneur.setText(nomprenom);
                }catch ( SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @FXML
    void validateReferenceDonneur(KeyEvent  event) {

    }

    @FXML
    void validateNumBenefice(KeyEvent  event) {
        String regExRIB = "^[0-9]{20}$";
        String regExRIP = "^[0-9]{7}$";
        if(rip.isSelected()){
            if(numCompteBenefice.getText().equals("") || numCompteBenefice.getText().equals(ripDonneur.getText()) || !numCompteBenefice.getText().matches(regExRIP)){
                numCompteBenefice.getStyleClass().add("error");
                invalidNumBenefice.setOpacity(1);
            }else{
                numCompteBenefice.getStyleClass().removeAll("error");
                invalidNumBenefice.setOpacity(0);
                if(numCompteBenefice.getText().length()==7){
                    String sql = "select cl.nom,cl.prenom from client cl , compte cp where cl.cin=cp.cin and cp.rip=? ";
                    String nomprenom="";
                    try {
                        PreparedStatement ps = conn.prepareStatement(sql);
                        ps.setString(1, numCompteBenefice.getText());
                        ResultSet res = ps.executeQuery();
                        while(res.next()){
                            nomprenom+=res.getString(1)+" "+res.getString(2);
                        }
                        nomPrenomBenefice.setText(nomprenom);
                    }catch ( SQLException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        if(rib.isSelected()){
            if(numCompteBenefice.getText().equals("") || numCompteBenefice.getText().equals(ripDonneur.getText()) || !numCompteBenefice.getText().matches(regExRIB)){
                numCompteBenefice.getStyleClass().add("error");
                invalidNumBenefice.setOpacity(1);
            }else{
                numCompteBenefice.getStyleClass().removeAll("error");
                invalidNumBenefice.setOpacity(0);
            }
        }

    }

    @FXML
    void validateNomBenefice(KeyEvent  event) {
        String regEx = "^[a-zA-Z][a-zA-Z .,'-]*$";
        if(nomPrenomBenefice.getText().equals("") || !nomPrenomBenefice.getText().matches(regEx)){
            nomPrenomBenefice.getStyleClass().add("error");
            invalidNameBenefice.setOpacity(1);
        }else{
            nomPrenomBenefice.getStyleClass().removeAll("error");
            invalidNameBenefice.setOpacity(0);
        }
    }

    @FXML
    void btnValiderEnable(MouseEvent event) {
        if(!ripDonneur.getStyleClass().contains("error") && !nomPrenomDonneur.getStyleClass().contains("error") &&
                !montantDonneur.getStyleClass().contains("error")  &&
                !numCompteBenefice.getStyleClass().contains("error") && !nomPrenomBenefice.getStyleClass().contains("error") &&
            !ripDonneur.getText().equals("") && !nomPrenomDonneur.getText().equals("") && !montantDonneur.getText().equals("") &&
            !numCompteBenefice.getText().equals("") && !nomPrenomBenefice.getText().equals("")
        )
        {
            btnValider.setDisable(false);
        }else
        {
            btnValider.setDisable(true);
        }
    }

    @FXML
    void ribClicked(MouseEvent event) {
        if(rip.isSelected()){
            rip.setSelected(false);
        }
        numCompteBenefice.setDisable(false);
        numCompteBenefice.setPromptText("saisir un RIB ");
        numCompteBenefice.setText("");
        nomPrenomBenefice.setText("");
    }

    @FXML
    void ripClicked(MouseEvent event) {
        if(rib.isSelected()){
            rib.setSelected(false);
        }
        numCompteBenefice.setDisable(false);
        numCompteBenefice.setPromptText("saisir un RIP ");
        numCompteBenefice.setText("");
        nomPrenomBenefice.setText("");
        nomPrenomBenefice.getStyleClass().removeAll("error");
        invalidNameBenefice.setOpacity(0);
    }


    @FXML
    void reset(ActionEvent event) {
        ripDonneur.setText("");
        nomPrenomDonneur.setText("");
        montantDonneur.setText("");
        referenceDonneur.setText("");
        numCompteBenefice.setText("");
        nomPrenomBenefice.setText("");
        rip.setSelected(false);
        rib.setSelected(false);
        btnValider.setDisable(true);
        ripDonneur.getStyleClass().removeAll("error");
        nomPrenomDonneur.getStyleClass().removeAll("error");
        montantDonneur.getStyleClass().removeAll("error");
        numCompteBenefice.getStyleClass().removeAll("error");
        nomPrenomBenefice.getStyleClass().removeAll("error");
        invalidNum.setOpacity(0);
        invalidNameBenefice.setOpacity(0);
        invalidName.setOpacity(0);
        invalidAmount.setOpacity(0);
        invalidReference.setOpacity(0);
        invalidNumBenefice.setOpacity(0);
    }

    @FXML
    void submit(ActionEvent event) {
        boolean valid=true;
        if(compteClo(ripDonneur.getText())){
            animation();
            notification("compte cloturé","#DB8D8D",110);
            valid=false;
        }
        else if(soldeInsufisant(ripDonneur.getText())){
            animation();
            notification("solde insiffusant","#DB8D8D",130);
            valid=false;
            montantDonneur.getStyleClass().add("error");
            btnValider.setDisable(true);
            montantDonneur.requestFocus();
        }

        if(valid){
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Timestamp timestamp = new Timestamp(System.currentTimeMillis());
            String reference="149 "+sdf.format(timestamp);
            referenceDonneur.setText(reference);
            String sql;
            if(rip.isSelected())
                sql = "insert into public.virementglobal (reference,ripd,ripb,montant,nomprenomrib) values(?,?,?,?,?)";
            else
                sql = "insert into public.virementglobal (reference,ripd,rib,montant,nomprenomrib) values(?,?,?,?,?)";
            try {
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1,reference);
                ps.setString(2, ripDonneur.getText());
                ps.setString(3,numCompteBenefice.getText());
                ps.setDouble(4,Double.parseDouble(montantDonneur.getText()));
                if(rip.isSelected())
                    ps.setString(5,null);
                else
                    ps.setString(5,nomPrenomBenefice.getText());
                int i = ps.executeUpdate();
                if(i!=0){
                    System.out.println("Virement added successfully");
                    animation();
                    notification("Virement added successfully","#6FA066",185);
                }
                ps.close();
            }catch (SQLException e) {
                e.printStackTrace();
            }
        }

    }
    public void resetAnimation(){
        bell.setRotate(0);
        notifPane.getChildren().clear();
        notifPane.setStyle(null);
    }
    public void closeNotification(){
        notifPane.getChildren().clear();
        notifPane.setStyle(null);
    }

    public boolean compteClo(String numRIP){
        String sql1 = "select compteclo from compte where rip=?";
        int clo=0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql1);
            ps.setString(1, numRIP);
            ResultSet res = ps.executeQuery();
            while(res.next()){
                clo=res.getInt(1);
            }

            if(clo==1){
                return true;
            }
            ps.close();
        }catch ( SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    public boolean soldeInsufisant(String numRIP){
        String sql1 = "select solde from compte where rip=?";
        double solde=0;
        try {
            PreparedStatement ps = conn.prepareStatement(sql1);
            ps.setString(1, ripDonneur.getText());
            ResultSet res = ps.executeQuery();
            while(res.next()){
                solde=res.getDouble(1);
            }
            if(solde<Double.parseDouble(montantDonneur.getText())){
                return true;
            }
            ps.close();
        }catch ( SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void notification(String value,String background,double width){
        Label mylabel=new Label(value);
        mylabel.setStyle("-fx-text-fill : #FFFFFF");
        notifPane.setMinWidth(width);
        notifPane.setStyle("-fx-background-color : "+background);
        URL resource = getClass().getResource("images/close.png");
        close=new ImageView(new Image(String.valueOf(resource)));
        HBox box=new HBox();
        box.setPadding(new Insets(5,5,10,5));
        box.setSpacing(5);
        box.getChildren().add(mylabel);
        box.getChildren().add(close);
        //box.setAlignment(Pos.TOP_RIGHT);
        notifPane.getChildren().add(box);

        close.addEventHandler(MouseEvent.MOUSE_CLICKED,e->closeNotification());
    }
    public void animation(){
        RotateTransition rotate =new RotateTransition();
        rotate.setNode(bell);
        rotate.setDuration(Duration.millis(300));
        rotate.setCycleCount(30);
        rotate.setFromAngle(-60);
        rotate.setToAngle(60);
        rotate.setAutoReverse(true);
        rotate.setOnFinished(e->resetAnimation());
        rotate.play();
    }

    public void handleButtonAction(ActionEvent event) {
    }

    /*public int getIdVirement(){
        String query ="select count(*) from virement limit 1";
        Statement st;
        ResultSet res;
        int count=0;
        try {
            st=this.conn.createStatement();
            res=st.executeQuery(query);
            while(res.next()){
                count=res.getInt("count");
            }

        }catch (Exception ex){
            ex.printStackTrace();
        }
        if(count==0){
            return  1;
        }else{
            String q ="select max(id) as maxid from virement limit 1";
            Statement s;
            ResultSet rs;
            int id=0;
            try {
                s=this.conn.createStatement();
                rs=s.executeQuery(query);
                while(rs.next()){
                    id=rs.getInt("maxid");
                }

            }catch (Exception ex){
                ex.printStackTrace();
            }
            return id+1;
        }
    }*/



}
