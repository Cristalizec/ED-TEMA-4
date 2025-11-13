module com.amilcarsystems.graphvisualizer {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.graphvisualizer to javafx.fxml;
    exports com.amilcarsystems.graphvisualizer;
    exports com.amilcarsystems.graphvisualizer.controller;
    opens com.amilcarsystems.graphvisualizer.controller to javafx.fxml;
}