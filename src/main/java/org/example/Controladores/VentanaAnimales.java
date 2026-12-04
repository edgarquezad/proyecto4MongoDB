package org.example.Controladores;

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
import org.example.Modelos.Estado;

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
    public void cargarTabla() {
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
        URL url = getClass().getResource("/Vistas/Animal/FormularioAnimales.fxml");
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
            ;
            GestorLogs.logger.log(Level.SEVERE, "Erro al actualizar la tabla", e);

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Error al intentar agregar animal");
            alert.showAndWait();

        }


    }


    public void editarAnimal() {

        Animal animalSeleccionado = tablaAnimales.getSelectionModel().getSelectedItem();
        if (animalSeleccionado == null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Editar Animal");
            alert.setContentText("no se ha seleccionado ningun animal de la lista");
            alert.showAndWait();
            throw new RuntimeException("Error al editar animal");

        }

        URL url = getClass().getResource("/Vistas/Animal/FormularioAnimales.fxml");
        if (url == null) {
            throw new IllegalArgumentException("Fichero no encontrado");
        }

        try {

            FXMLLoader cargarFormulario = new FXMLLoader(url);

            Parent contenidoFormulario = (Parent) cargarFormulario.load();

            FormularioAnimales formulario = cargarFormulario.getController();
            formulario.setventaAnimales(this);
            formulario.setPiezaSeleccionada(animalSeleccionado);

            Stage nuevaVentana = new Stage();
            nuevaVentana.setTitle("Editar Animal");
            nuevaVentana.setScene(new Scene(contenidoFormulario));
            nuevaVentana.setResizable(false);
            nuevaVentana.show();


        } catch (Exception e) {
            GestorLogs.logger.log(Level.SEVERE, "Error al editar formulario Usuarios", e);
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("no se ha podido modificar el formulario");
            alert.showAndWait();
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
        System.out.printf("reultado" + resultado);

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
        if (listaAnimales.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("No se han encontrado animales.");
            alert.showAndWait();
        } else {
            tablaAnimales.getItems().setAll(listaAnimales);

        }


    }

    public void limpiar() {
        txtBuscar.setText("");

    }
}
