module co.edu.uniquindio.habilitacion {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.desktop;

    opens co.edu.uniquindio.habilitacion to javafx.fxml;
    exports co.edu.uniquindio.habilitacion;
    exports co.edu.uniquindio.habilitacion.viewController;
    exports co.edu.uniquindio.habilitacion.Module;

    opens co.edu.uniquindio.habilitacion.Module to javafx.fxml;
    opens co.edu.uniquindio.habilitacion.viewController to javafx.fxml;

}