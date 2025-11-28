package co.edu.uniquindio.habilitacion.viewController;

import co.edu.uniquindio.habilitacion.Module.Cliente;
import co.edu.uniquindio.habilitacion.Module.InmobiliariaData;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ClienteView {
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCorreo;


    @FXML
    protected void guardarCliente() {
        Cliente c = new Cliente(txtNombre.getText(), txtTelefono.getText(), txtCorreo.getText());
        InmobiliariaData.getClientes().add(c);
        limpiarCampos();
    }
    private void limpiarCampos() {
        txtNombre.clear();
        txtTelefono.clear();
        txtCorreo.clear();
    }

}
