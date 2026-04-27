module com.poste.virement {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.poste.virement to javafx.fxml;
    exports com.poste.virement;

}