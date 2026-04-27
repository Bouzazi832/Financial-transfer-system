package com.poste.virement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Stream;

public class ListeFileVir implements Initializable{
public   static ObservableList<virementFini> list;
    @FXML
    private TableColumn<virementFini, String> Montant;

    @FXML
    private Button btnEdit;


    @FXML
    private Button genereFile1;

    @FXML
    private Label donneurName;

    @FXML
    private Text montantSaisie;

    @FXML
    private Text montantVerser;

    @FXML
    private TableColumn<virementFini, String> motif;

    @FXML
    private Text nbrTotaleVirement;

    @FXML
    private TableColumn<virementFini, String> nomprenom;

    @FXML
    private TableColumn<virementFini,String> numCompte;

    @FXML
    private TableColumn<virementFini, String> refDossierPaiment;



    @FXML
    private TableColumn<virementFini, Button> update;

    @FXML
    private TableView<virementFini> tableView;
    public static TableView<virementFini> tableView2;

    @FXML
    private Text nbrVirementSaisie;

    @FXML
    private Button uploadF1;
    String Firstline;
    String ripDonneur;
    String nomprenomDonneur;
    static int rowNum;

    private  String nomprenom1;
    private  String reference1;
    private  String montant1;

    FileChooser filechooser= new FileChooser();
    String filename;
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        try {
            filechooser.setInitialDirectory(new File(path()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        tableView2=tableView;
         genereFile1.setDisable(true);


    }
    String path() throws IOException {
        String sd = Files.readAllLines(Paths.get("config.txt")).get(0);
        return sd;
    }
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
        System.out.println("count = "+(count-1));
        return count-1;
    }
   int nbrTotaleVirement1() throws IOException {
       String sd = Files.readAllLines(Paths.get(filename)).get(0);
       String nb=cut(sd,44,10);
       System.out.println("nb="+nb);
        return Integer.parseInt(nb);
   }



    @FXML
    void uploadF(MouseEvent event) throws IOException {
        System.out.println("cliked");
        File file=filechooser.showOpenDialog(new Stage());
        filename=path()+file.getName();

        if (file!=null){
            setListVir();
            System.out.println("CountLine= "+ countLine(filename));

            montantVerser.setText(String.valueOf(getMontantTotale()));
            montantSaisie.setText(String.valueOf(getSum()));
            nbrTotaleVirement.setText(String.valueOf(nbrTotaleVirement1()));
            nbrVirementSaisie.setText(String.valueOf(countLine(filename)));
            ripDonneur=cut(Files.readAllLines(Paths.get(filename)).get(1),106,20);
            nomprenomDonneur=cut(Files.readAllLines(Paths.get(filename)).get(1),71,30);
            donneurName.setText(cut(Files.readAllLines(Paths.get(filename)).get(1),71,30));
             if (Double.parseDouble(montantVerser.getText())==Double.parseDouble(montantSaisie.getText())
                && Integer.parseInt(nbrTotaleVirement.getText())==Integer.parseInt(nbrVirementSaisie.getText()) ){
                genereFile1.setDisable(false);
                btnEdit.setDisable(true);
            }

        }

    }

    private Double getMontantTotale() throws IOException {
        String sd = Firstline;
        String nb =cut(sd,29,15);
        return Double.parseDouble(nb);
    }

    @FXML
    void genereFile(MouseEvent event) throws IOException {
        File f = new File(filename);
        f.delete();
        ObservableList<virementFini> list=tableView.getItems();
        FileWriter fstream1 = new FileWriter(filename,true);
        BufferedWriter out1 = new BufferedWriter(fstream1);
        out1.write(Firstline);
        out1.close();
        for (virementFini vr:list){
        /*******
         * a avoir numlot et ref *****/
                String numLot="0000";

               // String  refDossierPai=generateur(10,refDossierPaiment.getText());
                String codebanquebeneficaire=vr.getNumCompte() ;
                String codeAgenceBenificiaire=vr.getNumCompte();
                int numVir= countLine(filename);
                String line="110117000"+getDate()+numLot+"2178800"
                        +generateur(15,String.valueOf(vr.getMontant()).replace(".",""))
                        +generateur(7,String.valueOf(numVir+1))
                        + generateur(20,ripDonneur)
                        +leftGenerateur(30,nomprenomDonneur,false)
                        +codebanquebeneficaire.substring(0,2)
                        +codeAgenceBenificiaire.substring(2,5)
                        +String.valueOf(vr.getNumCompte())
                        +leftGenerateur(30,vr.getNomprenom(),false)
                        +leftGenerateur(20,vr.getRefDossierPaiment(),false)
                        +"000"+leftGenerateur(45,vr.getMotif(),false)
                        +"00000000        "
                        +"0"
                        +"1"
                        +"0"
                        ;
                System.out.println("line = " +line);
                System.out.println("FFNAme= "+ filename);
               // System.out.println("longeur nom = "+ leftGenerateur(30,nomPrenomDonneur.getText(),false).length());
                try{
                    FileWriter fstream = new FileWriter(filename,true);
                    BufferedWriter out = new BufferedWriter(fstream);
                    out.write("\n"+leftGenerateur(280,line,true));
                    out.close();
                }catch (Exception e){
                    System.err.println("Error while writing to file: " +
                            e.getMessage());
                }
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
           // ch=ch+temp+'$';

            return ch;
        }else
            ch=ch+temp;
        return ch;

    }
    @FXML
    void handleButtonAction(ActionEvent event) throws IOException {
        if (event.getSource() == btnEdit) {
            montantVerser.setText(String.valueOf(getMontantTotale()));
            montantSaisie.setText(String.valueOf(getSum()));
            nbrTotaleVirement.setText(String.valueOf(nbrTotaleVirement1()));
            if (Double.parseDouble(montantVerser.getText())==Double.parseDouble(montantSaisie.getText())
                    &&Integer.parseInt(nbrTotaleVirement.getText())==Integer.parseInt(nbrVirementSaisie.getText() )){
                genereFile1.setDisable(false);
                btnEdit.setDisable(true);
            }

        }
    }

    public  double getSum()
    {
        double sum = 0;

        TableColumn<virementFini, String> column =Montant;

        List<String> columnData = new ArrayList<>();
        for (virementFini item : tableView.getItems()) {
            columnData.add(String.valueOf(column.getCellObservableValue(item).getValue()));
        }
        for(String elem: columnData)
        {
            sum=sum+Double.parseDouble(elem);
        }
        return sum;
    }



    String getDate() {

        java.util.Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd");
        String format = formatter.format(date);
        return format;

    }



    @FXML
    public void rowClicked(MouseEvent event) {


    }
    private void setListVir() throws IOException {
        ObservableList<virementFini> list = showTable1();
        numCompte.setCellValueFactory(new PropertyValueFactory<virementFini , String>("numCompte"));
        nomprenom.setCellValueFactory(new PropertyValueFactory<virementFini , String>("nomprenom"));
        Montant.setCellValueFactory(new PropertyValueFactory<virementFini , String>("montant"));
        motif.setCellValueFactory(new PropertyValueFactory<virementFini , String>("motif"));
        refDossierPaiment.setCellValueFactory(new PropertyValueFactory<virementFini , String>("refDossierPaiment"));
        update.setCellValueFactory(new PropertyValueFactory<>("update"));
        tableView.setItems(list);


    }

    private void editTableCols() {
        numCompte.setCellFactory(TextFieldTableCell.forTableColumn());
        numCompte.setOnEditCommit(e->e.getTableView().getItems().get(e.getTablePosition().getRow()).setNumCompte(e.getNewValue()));
        nomprenom.setCellFactory(TextFieldTableCell.forTableColumn());
        nomprenom.setOnEditCommit(e->e.getTableView().getItems().get(e.getTablePosition().getRow()).setNomprenom(e.getNewValue()));
        Montant.setCellFactory(TextFieldTableCell.forTableColumn());
        Montant.setOnEditCommit(e->e.getTableView().getItems().get(e.getTablePosition().getRow()).setMontant(e.getNewValue()));
        motif.setCellFactory(TextFieldTableCell.forTableColumn());
        motif.setOnEditCommit(e->e.getTableView().getItems().get(e.getTablePosition().getRow()).setMotif(e.getNewValue()));
        refDossierPaiment.setCellFactory(TextFieldTableCell.forTableColumn());
        refDossierPaiment.setOnEditCommit(e->e.getTableView().getItems().get(e.getTablePosition().getRow()).setRefDossierPaiment(e.getNewValue()));
        tableView.setEditable(true);
        montantSaisie.setText(String.valueOf(getSum()));

    }

    String cut(String line , int debut , int fin){
        String temp="";
        for (int i=debut-1;i<(fin+debut)-1;i++) {
            temp =temp+ line.charAt(i);
        }
        return temp;
    }

    private ObservableList<virementFini> showTable1() throws IOException {
        BufferedReader reader;
        List<String> listOfStrings = new ArrayList<String>();
        String rib_rip;
        String motif1;
        String refDossierPaiment1;
        try {

            reader = new BufferedReader(new FileReader(
                    filename));
           Firstline= reader.readLine();
            String line = reader.readLine();

            while (line != null) {

                System.out.println("line ="+line);
               listOfStrings.add(line);
                line = reader.readLine();

            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }  for(String line:listOfStrings){
            System.out.println("line liste " + line);
        }
        list = FXCollections.observableArrayList();
        virementFini vr;
        for(String line:listOfStrings){
       // rib_rip=line.substring(106,20);
            rib_rip=cut(line,106,20);
            System.out.println("rib_rip="+rib_rip);
        //nomprenom1=line.substring(126,30);
            nomprenom1=cut(line,126,30);
            System.out.println( "nom prenom= "+nomprenom1 );
             montant1 =cut(line,29,15);
            System.out.println("montant ="+ montant1);


       motif1 = cut(line,179, 12);
       refDossierPaiment1=cut(line,156,10);
           vr=new virementFini(rib_rip,nomprenom1
        ,Double.parseDouble( montant1),motif1,refDossierPaiment1,new Button("update"));
            list.add(vr);
            System.out.println(vr.toString());
            editTableCols();
        }



        return list;
    }

}










