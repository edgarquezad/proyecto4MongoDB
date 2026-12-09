package org.example.Controladores.Adoptante;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.Metodos.AdoptanteService;
import org.example.Metodos.GestorLogs;
import org.example.Modelos.Adoptante;
import org.example.Modelos.ExportarJson;
import org.example.Modelos.ExportarXML;
import org.example.Utiles.PreferenciaAdopcion;
import org.example.Utiles.URLS;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;

public class VentanaAdoptante {
    public TextField txtBuscar;
    @FXML
    private TableView<Adoptante> tablaAdoptante;
    @FXML
    private TableColumn<Adoptante, String> colDni;
    @FXML
    private TableColumn<Adoptante, String> colNombre;
    @FXML
    private TableColumn<Adoptante, String> colApellido;
    @FXML
    private TableColumn<Adoptante, String> colTelefono;
    @FXML
    private TableColumn<Adoptante, String> colDireccion;
    @FXML
    private TableColumn<Adoptante, String> colEmail;
    @FXML
    private TableColumn<Adoptante, LocalDate> colFechaRegistro;
    @FXML
    private TableColumn<Adoptante, PreferenciaAdopcion> colPreferencia;

    private final AdoptanteService adoptanteService = new AdoptanteService();

    public void initialize() {
        colDni.setCellValueFactory(new PropertyValueFactory<>("dni"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colFechaRegistro.setCellValueFactory(new PropertyValueFactory<>("fechaRegistro"));
        colPreferencia.setCellValueFactory(new PropertyValueFactory<>("preferenciaAdopcion"));
        cargarTabla();


    }


    @FXML
    private void cargarTabla() {
        AdoptanteService adoptanteService = new AdoptanteService();
        List<Adoptante> lista = adoptanteService.listaAdoptante();
        tablaAdoptante.setItems(FXCollections.observableList(lista));
    }

    public void actualizarTabla() {
        cargarTabla();
    }


    public void formularioAgregar() {

        URL url = getClass().getResource(URLS.formularioAdoptante);
        if (url == null) {
            throw new RuntimeException("No se encontró el archivo FXML del formulario de adoptante");
        }

        try {
            FXMLLoader cargarFMXL = new FXMLLoader(url);
            Parent cargarFormulario = cargarFMXL.load();
            //capturamos la ventana

            formularioAdoptante formularioAdoptante = cargarFMXL.getController();
            formularioAdoptante.setVentanaAdoptante(this);

            Stage nuevaventa = new Stage();
            nuevaventa.setScene(new Scene(cargarFormulario));
            nuevaventa.show();


        } catch (Exception e) {
            GestorLogs.logger.log(Level.INFO, "Error al crear la nueva venta de formulario " + e);
        }
    }

    public void editarAdoptante() {
        System.out.println("SE HA EJECUTADO EDITARADOPTANTE");
        Adoptante adoptanteSeleccionado = tablaAdoptante.getSelectionModel().getSelectedItem();
        if (adoptanteSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de seleccion");
            alert.setContentText("No se a seleccionado ningun usuario de la lista ");
            alert.showAndWait();
            return;
        }
        URL url = getClass().getResource(URLS.formularioAdoptante);
        if (url == null) {
            throw new RuntimeException("No se ha podido cargar el FXML del formularioAdoptante");
        }
        try {

            FXMLLoader cargarFMXL = new FXMLLoader(url);
            Parent cargarFormulario = cargarFMXL.load();
            formularioAdoptante capturarSeleccion = cargarFMXL.getController();
            capturarSeleccion.setAdoptanteSeleccionado(adoptanteSeleccionado);
            capturarSeleccion.setVentanaAdoptante(this);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setScene(new Scene(cargarFormulario));
            nuevaVentana.showAndWait();


        } catch (Exception e) {
            GestorLogs.logger.log(Level.CONFIG, "error al crear la nueva venta formulario", e);
        }


    }

    public void eliminarAdoptante() {
        Adoptante adoptanteSeleccionado = tablaAdoptante.getSelectionModel().getSelectedItem();
        if (adoptanteSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eliminar animal");
            alert.setContentText("Selecciona un animal de la lista");
            alert.showAndWait();
            return;
        }

        AdoptanteService adoptanteService = new AdoptanteService();
        String resultado = adoptanteService.delete(adoptanteSeleccionado);

        if (resultado == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Usuario Eliminado");
            alert.setContentText("Aoptante eliminado correctamente");
            alert.showAndWait();
            actualizarTabla();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No se puede eliminar");
            alert.setHeaderText("El adoptante tiene adopciones asociadas");
            alert.setContentText(
                    "No es posible eliminar este adoptante porque tiene una o varias adopciones registradas.\n\n" +
                            "Para mantener la integridad de los datos, debes conservar este registro."
            );
            alert.showAndWait();
        }


    }

    public void limpiar() {
        txtBuscar.setText("");
        actualizarTabla();

    }

    public void buscar() {
        String buscar = txtBuscar.getText();
        List<Adoptante> lista = adoptanteService.busqueda(buscar);
        if (lista.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No se han encontrado animales.");
            alert.showAndWait();
        } else {
            //   tablaAdoptante.setItems(FXCollections.observableList(lista)); _-da problemas
            tablaAdoptante.getItems().setAll(lista);

        }

    }
    public void exportarJson() {
        Alert alerta ;
        if( ExportarJson.exportarAdoptantes()){

            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación JSON");
            alerta.setHeaderText(null);
            alerta.setContentText("Json se han exportado correctamente a adoptantes.json.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar .");
        }

        alerta.showAndWait();
    }


    public void exportarXml() {
        Alert alerta;
        if (ExportarXML.exportarAdoptantes()) {
            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación XML");
            alerta.setHeaderText(null);
            alerta.setContentText("xml se han exportado correctamente a adoptantes.XML.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar .");
        }

        alerta.showAndWait();


    }
}
