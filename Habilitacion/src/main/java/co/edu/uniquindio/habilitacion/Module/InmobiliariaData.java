package co.edu.uniquindio.habilitacion.Module;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class InmobiliariaData {
    private static final ObservableList<Cliente> clientes = FXCollections.observableArrayList();
    private static final ObservableList<Inmueble> inmuebles = FXCollections.observableArrayList();
    private static final ObservableList<Alquiler> alquiler = FXCollections.observableArrayList();

    public static ObservableList<Cliente> getClientes() {
        return clientes;
    }

    public static ObservableList<Inmueble> getInmuebles() {
        return inmuebles;
    }

    public static ObservableList<Alquiler> getAlquiler() {
        return alquiler;
    }



}
