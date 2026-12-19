module ec.edu.esfot.instituto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    //requires com.mysql;

    opens ec.edu.esfot.instituto.modelos to javafx.base;

    // opens ec.edu.esfot.instituto.controladores to javafx.fxml;  // Fase 8
    // exports ec.edu.esfot.instituto;                              // Fase 6
}