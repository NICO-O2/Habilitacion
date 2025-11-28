package co.edu.uniquindio.habilitacion.viewController;

import co.edu.uniquindio.habilitacion.Module.Cliente;
import co.edu.uniquindio.habilitacion.Module.InmobiliariaData;
import co.edu.uniquindio.habilitacion.Module.Inmueble;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

import java.awt.event.ActionEvent;
import java.io.IOException;

public class InmuebleView {
    @FXML private TextField txtTipo;
    @FXML private TextField txtHabitaciones;
    @FXML private TextField txtCiudad;
    @FXML private TextField txtArriendo;

    @FXML
    protected void guardarInmueble() {
        Inmueble i = new Inmueble(txtTipo.getText(), txtHabitaciones.getText(), txtCiudad.getText(), Double.parseDouble(txtArriendo.getText()));
        InmobiliariaData.getInmuebles().add(i);
        limpiarCampos();
    }
    private void limpiarCampos() {
        txtTipo.clear();
        txtHabitaciones.clear();
        txtCiudad.clear();
        txtArriendo.clear();
    }





}
