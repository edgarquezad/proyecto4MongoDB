package org.example.Controladores.Adopcion;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Metodos.AdopcionService;
import org.example.Metodos.AdoptanteService;
import org.example.Metodos.AnimalService;
import org.example.Modelos.Adopcion;
import org.example.Modelos.Adoptante;
import org.example.Modelos.Animal;
import org.example.Utiles.EstadoAdopcion;

public class FormularioAdopcion {

    @FXML
    private TextField txtId;
    @FXML
    private ComboBox<Animal> cbNombreAnimal;
    @FXML
    private ComboBox<Adoptante> cbNombreAdoptante;
    @FXML
    private DatePicker dpFechaSolicitud;
    @FXML
    private DatePicker dpFechaResolucion;
    @FXML
    private ComboBox<EstadoAdopcion> cbEstadoAdopcion;

    @FXML
    private Button btnCancelar;

    private final AdoptanteService adoptanteService = new AdoptanteService();
    private final AdopcionService adopcionService = new AdopcionService();
    private final AnimalService animalService = new AnimalService();
    private Adopcion adopcionSelecionado;
    private VentanaAdopcion ventanaAdopcion;

    public void setVentanaAdopcion(VentanaAdopcion ventanaAdopcion) {
        this.ventanaAdopcion = ventanaAdopcion;

    }

    public void setSeleccionAdopcion(Adopcion adopcionSeleccionada) {
        this.adopcionSelecionado = adopcionSeleccionada;

        this.txtId.setText(String.valueOf(adopcionSeleccionada.getId()));
        txtId.setEditable(false);
        this.cbNombreAnimal.setValue(adopcionSeleccionada.getAnimal());
        this.cbNombreAdoptante.setValue(adopcionSeleccionada.getAdoptante());
        this.dpFechaResolucion.setValue(adopcionSeleccionada.getFechaResolucion());
        this.dpFechaSolicitud.setValue(adopcionSeleccionada.getFechaSolicitud());
        this.cbEstadoAdopcion.setValue(adopcionSeleccionada.getEstadoAdopcion());


    }


    ///
    public void initialize() {
        txtId.setVisible(false);
        txtId.setManaged(false);
        cbNombreAdoptante.getItems().setAll(adoptanteService.listaAdoptante());
        cbNombreAnimal.getItems().setAll(animalService.obtenerTodos());
        cbEstadoAdopcion.getItems().setAll(EstadoAdopcion.values());
    }


    @FXML
    private void guardarAdopcion() {
        Adopcion adopcion = new Adopcion(
                0, cbNombreAnimal.getValue(),
                cbNombreAdoptante.getValue(),
                dpFechaResolucion.getValue(),
                dpFechaSolicitud.getValue(),
                cbEstadoAdopcion.getValue()
        );

        String resultado = adopcionService.addAdopcion(adopcion);

        if (resultado == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Informacion ");
            alert.setHeaderText("Adopcion guardada con Exito");
            alert.showAndWait();
            ventanaAdopcion.actualizarTabla();
            cerrar();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al Agregar la adopcion");
            alert.setHeaderText(resultado);
            alert.showAndWait();
        }


    }

    @FXML
    private void editarAdopcion() {
        adopcionSelecionado.setAnimal(cbNombreAnimal.getValue());
        adopcionSelecionado.setAdoptante(cbNombreAdoptante.getValue());
        adopcionSelecionado.setFechaResolucion(dpFechaResolucion.getValue());
        adopcionSelecionado.setFechaSolicitud(dpFechaSolicitud.getValue());
        adopcionSelecionado.setEstadoAdopcion(cbEstadoAdopcion.getValue());

        String resultado = adopcionService.update(adopcionSelecionado);
        if (resultado == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmacion");
            alert.setContentText("la modificacion a sido realizada con exito");
            alert.showAndWait();
            ventanaAdopcion.actualizarTabla();
            cerrar();


        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(resultado);
            alert.showAndWait();
        }
    }

    public void guardar() {
        if (adopcionSelecionado == null) {
            guardarAdopcion();
        } else {
            editarAdopcion();
        }

    }

    @FXML
    private void cerrar() {
        Stage stage = (Stage) btnCancelar.getScene().getWindow();
        stage.close();

    }
}
