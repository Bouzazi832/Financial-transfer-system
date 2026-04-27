package com.poste.virement;

import com.poste.virement.entity.DbConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import java.net.URL;
import java.sql.*;
import java.util.*;
import java.util.Date;
import java.util.stream.Stream;

import static java.lang.Integer.parseInt;
import static java.lang.Integer.valueOf;


public class VirSalController implements Initializable {
    static String FFName;

    ZoneId z = ZoneId.of("Africa/Tunis");
    ZoneId zoneId = ZoneId.of("America/Montreal");
    LocalDate localDate = LocalDate.now(zoneId);


    private Connection conn;

    @FXML
    private TextField MontantBeneficie;

    @FXML
    private Button btnValider;

    @FXML
    private Label invalidAmount;
    @FXML
    private TextField motif;
    @FXML
    private TextField refDossierPaiment;
    @FXML
    private Label invalidName;

    @FXML
    private Label invalidNameBenefice;
    @FXML
    private Label invalidAmount1;
    @FXML
    private Label invalidNum;
    @FXML
    private Label lableNbreCompte;
    @FXML
    private Label invalidNumBenefice;

    @FXML
    private TextField montantDonneur;
    @FXML
    private TextField refdonneurBenificie;
    @FXML
    private TextField nbrCompte;
    @FXML
    private TextField numCompteRest;
    @FXML
    private TextField nomPrenomBenefice;

    @FXML
    private TextField nomPrenomDonneur;

    @FXML
    private Pane notifPane;

    @FXML
    private TextField numCompteBenefice;

    @FXML
    private TextField referenceDonneur;

    @FXML
    private CheckBox rib;

    @FXML
    private CheckBox rip;

    @FXML
    private TextField ripDonneur;

    @FXML
    private Button testB;
    @FXML
    private Button testB2;
    @FXML
    private Button viderFile;
    @FXML
    private Button testB2reset;

    @FXML
    private Button testBreset;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
     benfDisable();


    }

    @FXML
    void btnValiderEnable(MouseEvent event) {
        if (!ripDonneur.getStyleClass().contains("error") &&
                !nomPrenomDonneur.getStyleClass().contains("error") &&
                !montantDonneur.getStyleClass().contains("error") &&
                !numCompteBenefice.getStyleClass().contains("error") &&
                !nomPrenomBenefice.getStyleClass().contains("error") &&
                !ripDonneur.getText().equals("") &&
                !nomPrenomDonneur.getText().equals("") &&
                !montantDonneur.getText().equals("") &&
                !numCompteBenefice.getText().equals("") &&
                !nomPrenomBenefice.getText().equals("")
        ) {
            btnValider.setDisable(false);
        } else {
            btnValider.setDisable(true);
        }
    }

    @FXML
    void handleButtonAction(ActionEvent event) throws IOException, SQLException {
       if(event.getSource()==testB){
           if(verifInput()==true){
               createFinalFile();
                referenceDonneur.setText(refer());
                refdonneurBenificie.setText(refer());
               testB.setDisable(true);
               benfEnable();
               donneurDisable();
               numCptReste();}
           else alertWorning("error du saisie!!");

       }
       if (event.getSource() == testB2){
           if(verifInput2()==true){
               finalFileInsertVir();
               numCptReste();
               clearBenif();
           } else alertWorning("error du saisie!!");

       }
    }

    @FXML
    void validatBenif1(KeyEvent event){
        String regEx = "^[0-9]+(\\.[0-9]+)?$";
        if (MontantBeneficie.getText().equals("") || !MontantBeneficie.getText().matches(regEx) || Double.parseDouble(MontantBeneficie.getText()) <= 0) {
            MontantBeneficie.getStyleClass().add("error");
            invalidAmount1.setOpacity(1);

        } else {
            MontantBeneficie.getStyleClass().removeAll("error");
            invalidAmount1.setOpacity(0);
        }
    }
    @FXML
    void validateNomBenif(KeyEvent event){
        String regEx = "^[a-zA-Z][a-zA-Z .,'-]*$";
        if (nomPrenomBenefice.getText().equals("") || !nomPrenomBenefice.getText().matches(regEx)) {
            nomPrenomBenefice.getStyleClass().add("error");
            invalidNameBenefice.setOpacity(1);

        } else {
            nomPrenomBenefice.getStyleClass().removeAll("error");
            invalidNameBenefice.setOpacity(0);
        }

    }
    @FXML
    void invalidNumBenif(KeyEvent event) {
        System.out.println("yekhm");
        String regEx = "^\\d{20}$";
        if (numCompteBenefice.getText().equals("")  || !numCompteBenefice.getText().matches(regEx)) {
            numCompteBenefice.getStyleClass().add("error");
            invalidNumBenefice.setOpacity(1);

        } else {
            numCompteBenefice.getStyleClass().removeAll("error");
            invalidNumBenefice.setOpacity(0);
        }
    }
    @FXML
    void vaidateNbreCompte(KeyEvent event) {
        String regEx = "^[0-9]+(\\.[0-9]+)?$";
        if (nbrCompte.getText().equals("") || !nbrCompte.getText().matches(regEx) || Double.parseDouble(montantDonneur.getText()) <= 0) {
            nbrCompte.getStyleClass().add("error");
            lableNbreCompte.setOpacity(1);

        } else {
            nbrCompte.getStyleClass().removeAll("error");
            lableNbreCompte.setOpacity(0);
        }
    }

    void clearBenif(){
        numCompteBenefice.setText("");
        nomPrenomBenefice.setText("");
        MontantBeneficie.setText("");
        rip.setSelected(false);
        rib.setSelected(false);
        refDossierPaiment.setText("");
    }
    private void finalFileInsertVir() throws IOException {
        String numLot="0000";
        String  refDossierPai=generateur(10,refDossierPaiment.getText());
        String codebanquebeneficaire=numCompteBenefice.getText() ;
        String codeAgenceBenificiaire=numCompteBenefice.getText();
        int numVir= countLine(path()+FFName);
        String line="110117000"+getDate()+numLot+"2178800"
                +generateur(15,MontantBeneficie.getText())
                +generateur(7,String.valueOf(numVir))
                + generateur(20,ripDonneur.getText())
                +leftGenerateur(30,nomPrenomDonneur.getText().toUpperCase(),false)
                +codebanquebeneficaire.substring(0,2)
                +codeAgenceBenificiaire.substring(2,5)
                +numCompteBenefice.getText()
                +leftGenerateur(30,nomPrenomBenefice.getText().toUpperCase(),false)
                +leftGenerateur(20,refDossierPai,false)
                +"000"+leftGenerateur(45,motif.getText().toUpperCase(),false)
                +"00000000        "
                +"0"
                +"1"
                +"0"
                ;
        System.out.println("line = " +line);
        System.out.println("FFNAme= "+ FFName);
        System.out.println("longeur nom = "+ leftGenerateur(30,nomPrenomDonneur.getText().toUpperCase(),false).length());
        try{
            FileWriter fstream = new FileWriter(path()+FFName,true);
            BufferedWriter out = new BufferedWriter(fstream);
            out.write("\n"+leftGenerateur(280,line,true));
            out.close();
        }catch (Exception e){
            System.err.println("Error while writing to file: " +
                    e.getMessage());
        }
    }

    String getDate() {

        java.util.Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
        String format = formatter.format(date);
        return format;

    }
    int getSeq() {
        int count = 0;

        try (Stream<Path> files = Files.list(Paths.get(path()))) {
            count = (int) files.count();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return count;
    }
    String path() throws IOException {
        String sd = Files.readAllLines(Paths.get("config.txt")).get(0);
        return sd;
    }
    private void createFinalFile() throws IOException {

        try {
// Creating an object of a file
            //File fileFinale = new File("finalFiles\\FinaleFile_" + getDate() + "_" + (getSeq() + 1) + ".txt");
            File fileFinale = new File(path()+"\\FinaleFile_" +(getSeq() + 1) +"_"+nomPrenomDonneur.getText()+ "_" + ripDonneur.getText() +"_"+getDate()+ ".txt");

            FFName=fileFinale.getName();
            if (fileFinale.createNewFile()) {
                System.out.println("File created: " + fileFinale.getName());
                /*************/
                BufferedWriter writer = new BufferedWriter(new FileWriter(fileFinale, true));
                String line="110117000"+getDate()+generateur(4,String.valueOf(getSeq()))+"1178800"
                        +generateur(15, montantDonneur.getText())+generateur(10,nbrCompte.getText());
                writer.write(leftGenerateur(280,line,true));

                /**********/

                writer.close();
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }

    }

    private void benfEnable() {
        //motif.setDisable(false);
        refDossierPaiment.setDisable(false);
        numCompteBenefice.setDisable(false);
        nomPrenomBenefice.setDisable(false);
        MontantBeneficie.setDisable(false);


    }

    private boolean verifInput() {
        if (!ripDonneur.getStyleClass().contains("error") &&
                !nomPrenomDonneur.getStyleClass().contains("error") &&
                !montantDonneur.getStyleClass().contains("error") &&
                !nbrCompte.getStyleClass().contains("error") &&
                !ripDonneur.getText().equals("") &&
                !nomPrenomDonneur.getText().equals("") &&
                !montantDonneur.getText().equals("") &&
                !nbrCompte.getText().equals("") &&
                !motif.getText().equals("") &&
                !montantDonneur.getText().equals("")){
            return true;
        }else return false;
    }
    private boolean verifInput2() {
        if (!numCompteBenefice.getStyleClass().contains("error") &&
                !nomPrenomBenefice.getStyleClass().contains("error") &&
                !MontantBeneficie.getStyleClass().contains("error") &&
                !numCompteBenefice.getText().equals("") &&
                !nomPrenomBenefice.getText().equals("") &&
                !MontantBeneficie.getText().equals("") &&
                !refDossierPaiment.getText().equals("")){
            return true;
        }else return false;
    }

    private void alertWorning(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information Dialog");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void donneurDisable() {
        testB2.setDisable(false);
        testB.setDisable(true);
        ripDonneur.setDisable(true);
        montantDonneur.setDisable(true);
        nomPrenomDonneur.setDisable(true);
        nbrCompte.setDisable(true);
        motif.setDisable(true);

    }

    private void clearFile(String name) throws FileNotFoundException {
        File file = new File(name);
        PrintWriter writer = new PrintWriter(file);
        writer.print("");
        writer.close();
        System.out.println("clear with success");

    }


    @FXML
    void reset(ActionEvent event) {

    }



    @FXML
    void ribClicked(MouseEvent event) {
        if (rip.isSelected()) {
            rip.setSelected(false);
        }
        numCompteBenefice.setDisable(false);
        numCompteBenefice.setPromptText("saisir un RIB ");
        numCompteBenefice.setText("");
        nomPrenomBenefice.setText("");

    }

    @FXML
    void ripClicked(MouseEvent event) {
        if (rib.isSelected()) {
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
    void testB(MouseEvent event) {

    }

    @FXML
    void validateAmountDonneur(KeyEvent event) {
        String regEx = "^[0-9]+(\\.[0-9]+)?$";
        if (montantDonneur.getText().equals("") || !montantDonneur.getText().matches(regEx) || Double.parseDouble(montantDonneur.getText()) <= 0) {
            montantDonneur.getStyleClass().add("error");
            invalidAmount.setOpacity(1);

        } else {
            montantDonneur.getStyleClass().removeAll("error");
            invalidAmount.setOpacity(0);
        }
    }



    void benfDisable(){
        numCompteBenefice.setDisable(true);
        nomPrenomBenefice.setDisable(true);
        MontantBeneficie.setDisable(true);
        //motif.setDisable(true);
        refDossierPaiment.setDisable(true);

    }
    @FXML
    void validateNomDonneur(KeyEvent event) {
        String regEx = "^[a-zA-Z][a-zA-Z .,'-]*$";
        if (nomPrenomDonneur.getText().equals("") || !nomPrenomDonneur.getText().matches(regEx)) {
            nomPrenomDonneur.getStyleClass().add("error");
            invalidName.setOpacity(1);

        } else {
            nomPrenomDonneur.getStyleClass().removeAll("error");
            invalidName.setOpacity(0);
        }
    }


    @FXML
    void submit(ActionEvent event) {

    }



    @FXML
    void validateNumDonneur(KeyEvent event){
        String regEx = "^[0-9]{20}$";
        if (ripDonneur.getText().equals("") || ripDonneur.getText().equals(numCompteBenefice.getText()) || !ripDonneur.getText().matches(regEx)) {
            ripDonneur.getStyleClass().add("error");
            invalidNum.setOpacity(1);
        } else {
            ripDonneur.getStyleClass().removeAll("error");
            invalidNum.setOpacity(0);
        }
    }


    //calcul du sequance pour la creation du reference de transaction

    // generer le reference de transaction
    public String refer() throws SQLException {

        String ch = getDate() + generateur(4, String.valueOf(getSeq()));
        return ch;

    }
    // temp insert des donnes de donneur dans le fichier
    //Calcul nombre de ligne de fichier test2
    public  int countLine(String filename){
        int count = 0;
        try {
            File file = new File(filename);
            Scanner sc = new Scanner(file);
            while(sc.hasNextLine()) {
                sc.nextLine();
                count++;
            }
            sc.close();
        } catch (Exception e) {
            e.getStackTrace();
        }
        System.out.println("count = "+count);
        return count;
    }
    //return le solde de donneur

    private void numCptReste() throws IOException {
        numCompteRest.setDisable(true);
        if (nbrCompte.getText()==null){
            numCompteRest.setText("vide");
        }else {
            //File file = new File("finalFiles\\"+FFName);
            File file = new File(path()+FFName);
            if (file.length() != 0) {
                String num = nbrCompte.getText();
                int sum = (parseInt(num) - (countLine(path()+FFName)-1));
                numCompteRest.setText(String.valueOf(sum));
                if (sum==0){
                    testB2.setDisable(true);
                }
            } else numCompteRest.setText("vide");
        }

    }

    String generateur(int longeur, String ch){
        int  longCh=ch.length();
        String temp="";
        for (int i=0; i<longeur-longCh;i++) {
            temp=temp+"0";
        }
        ch=temp+ch;
        return ch;
    }
    String leftGenerateur(int longeur , String ch,boolean last){
        int  longCh=ch.length();
        String temp="";
        for (int i=0; i<longeur-longCh;i++) {
            temp=temp+" ";
        }if (last==true){

            ch=ch+temp.substring(1)+'$';
            return ch;
        }else
            ch=ch+temp;
        return ch;

    }
}




