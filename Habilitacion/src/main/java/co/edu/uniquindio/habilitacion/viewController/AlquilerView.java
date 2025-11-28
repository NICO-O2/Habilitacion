package co.edu.uniquindio.habilitacion.viewController;

import co.edu.uniquindio.habilitacion.Module.Alquiler;
import co.edu.uniquindio.habilitacion.Module.Cliente;
import co.edu.uniquindio.habilitacion.Module.InmobiliariaData;
import co.edu.uniquindio.habilitacion.Module.Inmueble;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class AlquilerView {
    @FXML private TableView<Alquiler> tablaAlquiler;
    @FXML private TableColumn<Alquiler, String> colCliente;
    @FXML private TableColumn<Alquiler, String> colInmueble;
    @FXML private TableColumn<Alquiler, String> colFechaInicio;
    @FXML private TableColumn<Alquiler, String> colFechaFin;
    @FXML private TableColumn<Alquiler, String> colValor;
    @FXML private TableColumn<Alquiler, String> colTotal;

    @FXML private ChoiceBox<Cliente> choiceCliente;
    @FXML private ChoiceBox<Inmueble> choiceInmueble;
    @FXML private DatePicker fechaInicio;
    @FXML private DatePicker fechaFin;

    @FXML
    protected void guardarAlquiler() {
        Cliente cliente = choiceCliente.getValue();
        Inmueble inmueble = choiceInmueble.getValue();

        if (cliente != null && inmueble != null) {
            Alquiler alquiler = new Alquiler(cliente,inmueble,fechaInicio.getValue(),fechaFin.getValue());
            InmobiliariaData.getAlquiler().add(alquiler);
            tablaAlquiler.setItems(InmobiliariaData.getAlquiler());

        }
        colCliente.setCellValueFactory(new PropertyValueFactory<>("cliente"));
        colInmueble.setCellValueFactory(new PropertyValueFactory<>("inmueble"));
        colFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));
        colFechaFin.setCellValueFactory(new PropertyValueFactory<>("fechaFin"));
        colValor.setCellValueFactory(new PropertyValueFactory<>("precioMes"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));

        }
    public void initialize(){
        choiceCliente.setItems(InmobiliariaData.getClientes());
        choiceInmueble.setItems(InmobiliariaData.getInmuebles());

    }


}
