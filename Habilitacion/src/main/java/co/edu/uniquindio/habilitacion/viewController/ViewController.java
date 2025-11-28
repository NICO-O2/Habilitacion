package co.edu.uniquindio.habilitacion.viewController;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class ViewController {
    @FXML
    private AnchorPane contenedorPrincipal;

    @FXML
    protected void mostrarClientes() {
        cargarVista("/co/edu/uniquindio/habilitacion/ClienteView.fxml");
    }
    @FXML
    protected void mostrarInmuebles() {
        cargarVista("/co/edu/uniquindio/habilitacion/inmuebleView.fxml");
    }
    @FXML
    protected void mostrarAlquiler(){
        cargarVista("/co/edu/uniquindio/habilitacion/Alquiler.fxml");
    }

    private void cargarVista(String rutaFXML) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaFXML));
            Parent vista = loader.load();
            contenedorPrincipal.getChildren().clear();
            contenedorPrincipal.getChildren().add(vista);

            AnchorPane.setTopAnchor(vista, 0.0);
            AnchorPane.setBottomAnchor(vista, 0.0);
            AnchorPane.setLeftAnchor(vista, 0.0);
            AnchorPane.setRightAnchor(vista, 0.0);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
