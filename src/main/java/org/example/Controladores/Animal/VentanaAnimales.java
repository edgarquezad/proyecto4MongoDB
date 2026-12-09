package org.example.Controladores.Animal;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.Metodos.AnimalService;
import org.example.Metodos.GestorLogs;
import org.example.Modelos.Animal;
import org.example.Modelos.ExportarJson;
import org.example.Modelos.ExportarXML;
import org.example.Utiles.Estado;
import org.example.Utiles.URLS;

import java.net.URL;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;

public class VentanaAnimales {

    public TextField txtBuscar;
    @FXML
    private TableView<Animal> tablaAnimales;

    @FXML
    private TableColumn<Animal, Integer> columnId;
    @FXML
    private TableColumn<Animal, String> colNombre;
    @FXML
    private TableColumn<Animal, Integer> colEdad;
    @FXML
    private TableColumn<Animal, String> colRaza;
    @FXML
    private TableColumn<Animal, String> colSexo;
    @FXML
    private TableColumn<Animal, String> colDescripcion;
    @FXML
    private TableColumn<Animal, Date> colFechaIngreso;
    @FXML
    private TableColumn<Animal, Estado> colEstado;

    public void initialize() {
        columnId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colRaza.setCellValueFactory(new PropertyValueFactory<>("raza"));
        colSexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colFechaIngreso.setCellValueFactory(new PropertyValueFactory<>("fechaIngreso"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        cargarTabla();


    }


    //cargamos la tabla
    @FXML
   private void cargarTabla() {
        AnimalService animalService = new AnimalService();
        tablaAnimales.getItems().clear();
        tablaAnimales.setItems(FXCollections.observableArrayList(animalService.obtenerTodos()));
    }

    @FXML
    public void actualizarTabla() {
        cargarTabla();
    }

    //abrimos un formulario preparado para añdir
    @FXML
    public void formularioAgregar() {
        URL url = getClass().getResource(URLS.formularioAnimal);
        if (url == null) {
            throw new IllegalArgumentException("Fichero no encontrado");
        }

        try {
            FXMLLoader cargarFxml = new FXMLLoader(url);
            Parent contenidoFormulario = (Parent) cargarFxml.load();

            FormularioAnimales formulario = cargarFxml.getController();
            formulario.setventaAnimales(this);


            Stage nuevaVentana = new Stage(); // creamos una nueva venta (esenario) no actualizamos el contenedor contenido
            nuevaVentana.setTitle("Agregar Animal");
            nuevaVentana.setScene(new Scene(contenidoFormulario));// lo q metemos en la venta
            nuevaVentana.setResizable(false); // evita cambios de tamaño
            nuevaVentana.show();


        } catch (Exception e) {

            GestorLogs.logger.log(Level.SEVERE, "Error al intentar abrir el formulario de animales", e);


        }


    }


    public void editarAnimal() {

        Animal animalSeleccionado = tablaAnimales.getSelectionModel().getSelectedItem();
        if (animalSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Editar Animal");
            alert.setContentText("no se ha seleccionado ningun animal de la lista");
            alert.showAndWait();
            throw new RuntimeException("No se ha seleccionado ningun Animal de la lista");

        }

        URL url = getClass().getResource(URLS.formularioAnimal);
        if (url == null) {
            throw new IllegalArgumentException("Fichero no encontrado");
        }

        try {

            FXMLLoader cargarFormulario = new FXMLLoader(url);

            Parent contenidoFormulario = cargarFormulario.load();

            FormularioAnimales formulario = cargarFormulario.getController();
            formulario.setventaAnimales(this);
            formulario.setPiezaSeleccionada(animalSeleccionado);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle("Editar Animal");
            nuevaVentana.setScene(new Scene(contenidoFormulario));
            nuevaVentana.setResizable(false);
            nuevaVentana.show();


        } catch (Exception e) {
            GestorLogs.logger.log(Level.SEVERE, "Error al intentar abrir el formulario", e);

        }

    }

    @FXML
    private void eliminar() {
        Animal animalSeleccionado = tablaAnimales.getSelectionModel().getSelectedItem();

        if (animalSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Eliminar animal");
            alert.setContentText("Selecciona un animal de la lista");
            alert.showAndWait();
            return;
        }

        AnimalService animalService = new AnimalService();
        String resultado = animalService.delete(animalSeleccionado);


        if (resultado == null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Animal eliminado");
            alert.setContentText("El animal se ha eliminado correctamente");
            alert.getButtonTypes().setAll(ButtonType.OK);
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al eliminar");
            alert.setContentText(resultado);
            alert.showAndWait();
        }

        actualizarTabla();
    }

    public void buscar() {
        AnimalService animalService = new AnimalService();

        String busqueda = txtBuscar.getText();
        List<Animal> listaAnimales = animalService.busqueda(busqueda);
        if (listaAnimales.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No se han encontrado animales.");
            alert.showAndWait();
        } else {
            tablaAnimales.getItems().setAll(listaAnimales);

        }


    }

    public void limpiar() {
        txtBuscar.setText("");
        actualizarTabla();

    }

    public void exportarXml() {
        Alert alerta;
      if( ExportarXML.exportarAnimales()){

        alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Exportación XML");
        alerta.setHeaderText(null);
        alerta.setContentText("XML se han exportado correctamente a animales.xml.");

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
       if( ExportarJson.exportarAnimales()){

           alerta = new Alert(Alert.AlertType.INFORMATION);
           alerta.setTitle("Exportación JSON");
           alerta.setHeaderText(null);
           alerta.setContentText("Json se han exportado correctamente a animales.json.");

       } else {

           alerta = new Alert(Alert.AlertType.ERROR);
           alerta.setTitle("Error de exportación");
           alerta.setHeaderText(null);
           alerta.setContentText("No se han podido exportar .");
       }

        alerta.showAndWait();
       }


}
