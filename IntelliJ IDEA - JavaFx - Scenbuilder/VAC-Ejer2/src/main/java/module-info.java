module com.brayansystem.vacejer2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.brayansystem.vacejer2 to javafx.fxml;
    exports com.brayansystem.vacejer2;
}