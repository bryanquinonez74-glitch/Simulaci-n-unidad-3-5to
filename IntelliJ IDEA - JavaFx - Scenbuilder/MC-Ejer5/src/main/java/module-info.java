module com.brayansystem.mcejer5 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.brayansystem.mcejer5 to javafx.fxml;
    exports com.brayansystem.mcejer5;
}