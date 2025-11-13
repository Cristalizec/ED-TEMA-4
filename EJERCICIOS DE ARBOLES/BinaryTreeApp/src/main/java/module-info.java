module com.amilcarsystems.binarytreeapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.binarytreeapp to javafx.fxml;
    exports com.amilcarsystems.binarytreeapp;
    exports com.amilcarsystems.binarytreeapp.controller;
    opens com.amilcarsystems.binarytreeapp.controller to javafx.fxml;
}