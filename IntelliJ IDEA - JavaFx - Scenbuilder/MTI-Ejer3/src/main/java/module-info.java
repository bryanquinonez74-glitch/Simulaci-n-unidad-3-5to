module com.brayansystem.mtiejer3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.brayansystem.mtiejer3 to javafx.fxml;
    exports com.brayansystem.mtiejer3;
}