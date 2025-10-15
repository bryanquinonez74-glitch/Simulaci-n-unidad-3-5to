module com.brayansystem.peejer7 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.brayansystem.peejer7 to javafx.fxml;
    exports com.brayansystem.peejer7;
}