module com.amilcarsystems.maxgraph {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.maxgraph to javafx.fxml;
    exports com.amilcarsystems.maxgraph;
    exports com.amilcarsystems.maxgraph.controller;
    opens com.amilcarsystems.maxgraph.controller to javafx.fxml;
}