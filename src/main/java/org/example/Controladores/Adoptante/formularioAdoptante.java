package org.example.Controladores.Adoptante;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Metodos.AdoptanteService;
import org.example.Modelos.Adoptante;
import org.example.Utiles.PreferenciaAdopcion;

import java.time.LocalDate;
import java.util.Arrays;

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
    private ComboBox<PreferenciaAdopcion> cbPreferencia;

    ///
    public void initialize() {
        cbPreferencia.getItems().addAll(PreferenciaAdopcion.values());

        cbPreferencia.getSelectionModel().select(PreferenciaAdopcion.Sin_preferencia);
    }

    private VentanaAdoptante ventanaAdoptante;
    private Adoptante adoptanteSeleccionado;
    private AdoptanteService adoptanteService = new AdoptanteService();

    public void setVentanaAdoptante(VentanaAdoptante ventanaAdoptante) {
        this.ventanaAdoptante = ventanaAdoptante;

    }

    public void setAdoptanteSeleccionado(Adoptante adoptante) {
        this.adoptanteSeleccionado = adoptante;

        this.txtDni.setText(adoptante.getDni());
        txtDni.setEditable(false);
        this.txtNombre.setText(adoptante.getNombre());
        this.txtApellido.setText(adoptante.getApellido());
        this.txtTelefono.setText(adoptante.getTelefono());
        this.txtDireccion.setText(adoptante.getDireccion());
        this.txtEmail.setText(adoptante.getEmail());
        this.dpFecha.setValue(adoptante.getFechaRegistro());
        this.cbPreferencia.setValue( adoptante.getPreferenciaAdopcion());
    }


    @FXML
    private void guardarAdoptante() {

        String dni = txtDni.getText().toUpperCase();
        String nombre = txtNombre.getText();
        String apellido = txtApellido.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();
        String email = txtEmail.getText();
        LocalDate fecha = dpFecha.getValue();
        PreferenciaAdopcion preferencia =cbPreferencia.getSelectionModel().getSelectedItem();


        Adoptante adoptante = new Adoptante(dni, nombre, apellido, telefono, direccion, email, fecha, preferencia);
        String resultado = adoptanteService.addAdoptante(adoptante);

        if (resultado == null) {

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Usuario agregado ");
            alert.setHeaderText("Usuario guardado con Exito");
            alert.showAndWait();
            ventanaAdoptante.actualizarTabla();
            cerrar();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al Agregar el Usuario");
            alert.setHeaderText(resultado);
            alert.showAndWait();
        }


    }
    @FXML
    private void editarAdoptente(){

        adoptanteSeleccionado.setNombre(txtNombre.getText());
        adoptanteSeleccionado.setApellido(txtApellido.getText());
        adoptanteSeleccionado.setTelefono(txtTelefono.getText());
        adoptanteSeleccionado.setDireccion(txtDireccion.getText());
        adoptanteSeleccionado.setEmail(txtEmail.getText());
        adoptanteSeleccionado.setFechaRegistro(dpFecha.getValue());
        adoptanteSeleccionado.setPreferenciaAdopcion(cbPreferencia.getValue());
        String resultado= adoptanteService.editAdoptante(adoptanteSeleccionado);

        if(resultado == null){
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Modiciacion exitosa");
            alert.setContentText("la modificacion a sido realizada con exito");
            alert.showAndWait();
            ventanaAdoptante.actualizarTabla();
            cerrar();


        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(resultado);
            alert.showAndWait();
        }
    }

    @FXML
    private void guardar() {
        if (adoptanteSeleccionado == null) {
            guardarAdoptante();
        } else {
            editarAdoptente();
        }

    }
    @FXML
    private void cerrar() {
        Stage stage = (Stage) btnCerrar.getScene().getWindow();
        stage.close();

    }
}
