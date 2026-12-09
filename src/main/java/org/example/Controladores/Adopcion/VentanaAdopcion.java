package org.example.Controladores.Adopcion;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.Metodos.AdopcionService;
import org.example.Metodos.GestorLogs;
import org.example.Modelos.*;
import org.example.Utiles.EstadoAdopcion;
import org.example.Utiles.URLS;

import java.net.URL;
import java.util.List;
import java.util.logging.Level;

public class VentanaAdopcion {
    public TextField txtBuscar;
    @FXML
    private TableView<Adopcion> tablaAdopcion;
    @FXML
    private TableColumn<Adopcion, Integer> colId;
    @FXML
    private TableColumn<Adopcion, Animal> colNombreAnimal;
    @FXML
    private TableColumn<Adopcion, Adoptante> colNombreAdoptante;
    @FXML
    private TableColumn<Adopcion, DatePicker> colFechaResolucion;
    @FXML
    private TableColumn<Adopcion, DatePicker> colFechaSolicitud;
    @FXML
    private TableColumn<Adopcion, EstadoAdopcion> colEstadoAdopcion;
    private final AdopcionService adopcionService = new AdopcionService();


    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombreAnimal.setCellValueFactory(new PropertyValueFactory<>("animal"));
        colNombreAdoptante.setCellValueFactory(new PropertyValueFactory<>("adoptante"));
        colFechaResolucion.setCellValueFactory(new PropertyValueFactory<>("fechaResolucion"));
        colFechaSolicitud.setCellValueFactory(new PropertyValueFactory<>("fechaSolicitud"));
        colEstadoAdopcion.setCellValueFactory(new PropertyValueFactory<>("estadoAdopcion"));

        cargarTabla();


    }

    private void cargarTabla() {
        try {
            List<Adopcion> lista = adopcionService.listaAdopciones();
            tablaAdopcion.setItems(FXCollections.observableList(lista));
        } catch (Exception e) {
            GestorLogs.logger.log(Level.SEVERE,
                    "Error al cargar la tabla de adopciones", e);

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("No se pudieron cargar las adopciones");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }

    }

    public void actualizarTabla() {
        cargarTabla();
    }


    public void formularioAgregar() {

        URL urls = getClass().getResource(URLS.formularioAdopcion);
        if (urls == null) {
            throw new RuntimeException("No se encontró el archivo FXML del formulario de adopción");
        }
        try {
            FXMLLoader cargardorFormulario = new FXMLLoader(urls);

            Parent vistaFormularioAdopcion = cargardorFormulario.load();
            FormularioAdopcion controladorFormularioAdopcion = cargardorFormulario.getController();
            controladorFormularioAdopcion.setVentanaAdopcion(this);

            Stage nuevaVentaFormulario = new Stage();
            nuevaVentaFormulario.setScene(new Scene(vistaFormularioAdopcion));
            nuevaVentaFormulario.show();


        } catch (Exception e) {
            String mensaje = "Error al cargar la interfaz del formulario de adopción";
            GestorLogs.logger.log(Level.SEVERE, mensaje, e);
            System.out.printf(mensaje);

        }

    }

    public void buscar() {
        String busqueda = txtBuscar.getText();
        List<Adopcion> list = adopcionService.busqueda(busqueda);
        if (list.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No se han encontrado adopciones");
            alert.showAndWait();
        } else {

            tablaAdopcion.getItems().setAll(list);

        }


    }

    public void limpiar() {
        txtBuscar.setText("");
        actualizarTabla();

    }

    public void editarAdopcion() {
        Adopcion seleccionAdopcion = tablaAdopcion.getSelectionModel().getSelectedItem();
        if (seleccionAdopcion == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error de seleccion");
            alert.setContentText("No se a seleccionado ningun elemento de la lista ");
            alert.showAndWait();
            return;
        }
        URL url = getClass().getResource(URLS.formularioAdopcion);
        if (url == null) {
            throw new RuntimeException("No se encontró el archivo FXML del formulario de adopción ");
        }
        try {
            FXMLLoader cargadorFormulario = new FXMLLoader(url);
            Parent vistaFormularioAdopcion = cargadorFormulario.load();
            FormularioAdopcion controladorFormularioAdopcion = cargadorFormulario.getController();
            controladorFormularioAdopcion.setSeleccionAdopcion(seleccionAdopcion);
            controladorFormularioAdopcion.setVentanaAdopcion(this);
            Stage nuevaVentaFormulario = new Stage();
            nuevaVentaFormulario.setScene(new Scene(vistaFormularioAdopcion));
            nuevaVentaFormulario.show();


        } catch (Exception e) {
            String mensaje = "Error al cargar la interfaz del formulario de adopción";
            GestorLogs.logger.log(Level.SEVERE, mensaje, e);

        }

    }

    public void eliminar() {

        Adopcion seleccionEliminar = tablaAdopcion.getSelectionModel().getSelectedItem();
        AdopcionService adopcionService = new AdopcionService();
        String resultado = adopcionService.delete(seleccionEliminar);
        if (resultado == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmacion");
            alert.setContentText("Eliminado correctamente");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Error en intentar elimninar la adopcion ");
            alert.showAndWait();

        }
    }
    public void exportarXml() {
        Alert alerta;
        if( ExportarXML.exportarAdopciones()){

            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación XML");
            alerta.setHeaderText(null);
            alerta.setContentText("XML se han exportado correctamente a adopcion.xml.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar .");
        }

        alerta.showAndWait();

    }
    public void exportarJson() {
        Alert alerta ;
        if( ExportarJson.exportarAdopciones()){

            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación JSON");
            alerta.setHeaderText(null);
            alerta.setContentText("Json se han exportado correctamente a adopciones.json.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar .");
        }

        alerta.showAndWait();
    }
}
