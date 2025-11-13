module com.amilcarsystems.visualgraphapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.visualgraphapp to javafx.fxml;
    exports com.amilcarsystems.visualgraphapp;
    exports com.amilcarsystems.visualgraphapp.controller;
    opens com.amilcarsystems.visualgraphapp.controller to javafx.fxml;
}