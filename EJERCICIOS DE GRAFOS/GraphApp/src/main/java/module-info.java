module com.amilcarsystems.graphapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.graphapp to javafx.fxml;
    exports com.amilcarsystems.graphapp;
    exports com.amilcarsystems.graphapp.controller;
    opens com.amilcarsystems.graphapp.controller to javafx.fxml;
}