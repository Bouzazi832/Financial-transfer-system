package com.poste.virement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.Scanner;
public class virAuto implements Initializable {
    FileChooser filechooser= new FileChooser();
    String filename;

    @FXML
    private TableColumn<virementFini, Double> Montant;

    @FXML
    private Button btnAnnuler;

    @FXML
    private Button btnValider;

    @FXML
    private TableColumn<virementFini, String> nomprenom;

    @FXML
    private Text montantVerser;

    @FXML
    private Text nbrVir;
    @FXML
    private TableColumn<virementFini, Integer> numCompte;

    @FXML
    private TableColumn<virementFini, String> reference;

    @FXML
    private TableView<virementFini> tableView;

    @FXML
    private TableColumn<virementFini, String> typeCompte;

    @FXML
    private Button uploadF1;

    @FXML
    void handleButtonAction(ActionEvent event) {


    }

    @FXML
    void rowClicked(MouseEvent event) {

    }

    @FXML
    void uploadF(MouseEvent event) throws IOException {
        System.out.println("cliked");
     File file=filechooser.showOpenDialog(new Stage());
     filename=file.getName();
    if (file!=null){
            setListVir();
            montantVerser.setText(String.valueOf(getSum()));
            nbrVir.setText(String.valueOf(countLine()-1));
        }

    }

    public ObservableList<virementFini> showTable() throws IOException {
        List<String> listOfStrings = new ArrayList<String>();
        FileReader fr = new FileReader(filename);
        String s = new String();
        char ch;
        while (fr.ready()) {
            ch = (char)fr.read();
            if (ch == '\n' || ch == ' ' || ch == ',') {
                listOfStrings.add(s.toString());
                s = new String();
            }
            else {
                s += ch;
            }
        }
        if (s.length() > 0) {
            listOfStrings.add(s.toString());
        }
        String[] array = listOfStrings.toArray(new String[0]);
        ObservableList<virementFini> list = FXCollections.observableArrayList();
        int start=0;
       // virementFini vr;
        while (start<array.length-1){
          //  vr=new virementFini(array[start],Integer.parseInt(array[start+1]),array[start+2],Double.parseDouble(array[start+3]), array[start+4]);
         //   list.add(vr);
         //   System.out.println(vr.toString());
            start=start+5;
        }
        return list;
    }

    private void setListVir() throws IOException {
        ObservableList<virementFini> list = showTable();
        typeCompte.setCellValueFactory(new PropertyValueFactory<virementFini , String>("typeCompte"));
        numCompte.setCellValueFactory(new PropertyValueFactory<virementFini , Integer>("numCompte"));
        nomprenom.setCellValueFactory(new PropertyValueFactory<virementFini , String>("nomprenom"));
        Montant.setCellValueFactory(new PropertyValueFactory<virementFini , Double>("montant"));
        reference.setCellValueFactory(new PropertyValueFactory<virementFini , String>("reference"));
        tableView.setItems(list);


    }
    public  int countLine(){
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
        return count;
    }
    public double getSum()
    {
        double sum = 0;

        TableColumn<virementFini, Double> column =Montant ;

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


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        filechooser.setInitialDirectory(new File("D:\\JavaFX"));
    }
}
