package org.example.Controladores.Adoptante;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Metodos.AdoptanteService;
import org.example.Modelos.Adoptante;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

public class formularioAdoptante {
    @FXML
    private Button btnCerrar;
    @FXML
    private TextField txtDni;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtApellido;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtDireccion;
    @FXML
    private TextField txtEmail;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private ComboBox cbPreferencia;

    ///
    public void initialize() {
        cbPreferencia.getItems().setAll(
                "Perros pequeños",
                "Perros medianos",
                "Perros grandes",
                "Gatos",
                "Cachorros",
                "Animales adultos",
                "Sin preferencia"
        );
    }

    private VentanaAdoptante ventanaAdoptante;

    public void setVentanaAdoptante(VentanaAdoptante ventanaAdoptante) {
        this.ventanaAdoptante = ventanaAdoptante;
    }

    @FXML
    private void cerrar() {

        Stage stage = (Stage) btnCerrar.getScene().getWindow();
        stage.close();

    }

    @FXML
    private void guardarAdoptante() {

        String dni = txtDni.getText();
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();
        String email = txtEmail.getText();
        LocalDate fecha = dpFecha.getValue();
        String preferencia = (String) cbPreferencia.getSelectionModel().getSelectedItem();

        Adoptante adoptante = new Adoptante(dni, nombre, apellido, telefono, direccion, email, fecha, preferencia);

        AdoptanteService adoptanteService = new AdoptanteService();
        String resultado = adoptanteService.addAdoptante(adoptante);

        if (resultado == null) {

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Usuario agregado ");
            alert.setHeaderText("Usuario Guarado con Exito");
            alert.showAndWait();
            cerrar();
            ventanaAdoptante.actualizarTabla();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al Agregar el Usuario");
            alert.setHeaderText(resultado);
            alert.showAndWait();
        }


    }

    public void guardar(ActionEvent actionEvent) {


    }
}
