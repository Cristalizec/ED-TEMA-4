module com.amilcarsystems.dynamicgraphfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.amilcarsystems.dynamicgraphfx to javafx.fxml;
    exports com.amilcarsystems.dynamicgraphfx;
    exports com.amilcarsystems.dynamicgraphfx.controller;
    opens com.amilcarsystems.dynamicgraphfx.controller to javafx.fxml;
}