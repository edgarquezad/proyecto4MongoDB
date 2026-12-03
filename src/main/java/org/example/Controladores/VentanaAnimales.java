package org.example.Controladores;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.Metodos.AnimalService;
import org.example.Modelos.Animal;
import org.example.Modelos.Estado;

import java.net.URL;
import java.util.Date;

public class VentanaAnimales {
    public Button btnAgregar;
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
        animalService.obtenerTodos();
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




        }catch(Exception e){
            e.printStackTrace();

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error al intentar agregar animal");
            alert.setContentText(e.getMessage());
            alert.showAndWait();

        }



    }


}
