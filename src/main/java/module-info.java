module ec.edu.esfot.instituto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens ec.edu.esfot.instituto.modelos to javafx.base;

    opens ec.edu.esfot.instituto.controladores to javafx.fxml;
    exports ec.edu.esfot.instituto;
}