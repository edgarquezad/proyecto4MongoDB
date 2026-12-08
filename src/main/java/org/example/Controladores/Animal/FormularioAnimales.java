package org.example.Controladores.Animal;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Metodos.AnimalService;
import org.example.Modelos.Animal;
import org.example.Utiles.Estado;

import java.time.LocalDate;
import java.util.Optional;

public class FormularioAnimales {

    @FXML
    private Button btnCerrar;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtEdad;
    @FXML
    private ComboBox<String> cbSexo;
    @FXML
    private ComboBox<String> cbRaza;
    @FXML
    private TextArea txtDescripcion;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private ComboBox<Estado> cbEstado;


    AnimalService animalService = new AnimalService();

    private VentanaAnimales ventanaAnimales;
    private Animal animalSeleccionado;

    public void setPiezaSeleccionada(Animal animal) {
        this.animalSeleccionado = animal;

        this.txtNombre.setText(animal.getNombre());
        this.txtEdad.setText(String.valueOf(animal.getEdad()));
        this.cbSexo.setValue(animal.getSexo());
        this.cbRaza.setValue(animal.getRaza());
        this.cbEstado.setValue(animal.getEstado());
        this.txtDescripcion.setText(animal.getDescripcion());
        this.dpFecha.setValue(animal.getFechaIngreso());


    }

    public void setventaAnimales(VentanaAnimales ventanaAnimales) {
        this.ventanaAnimales = ventanaAnimales;

    }


    @FXML
    private void initialize() {

        cbSexo.getItems().addAll(
                "Macho",
                "Hembra");

        cbRaza.getItems().addAll(
                "Labrador",
                "Pastor Alemán",
                "Golden Retriever",
                "Bulldog",
                "Caniche",
                "Chihuahua",
                "Husky",
                "Bóxer",
                "Mestizo",
                "Otros"

        );

        cbEstado.getItems().addAll(
                Estado.disponible,
                Estado.reservado,
                Estado.adoptado,
                Estado.tratamiento
        );
    }

    @FXML
    private void guardarAnimal() {

        boolean valido = false;
        int edad = 0;

        if (!valido) {
            if (!txtEdad.getText().trim().isEmpty()) {
                edad = Integer.parseInt(txtEdad.getText());
            }

            String nombre = txtNombre.getText();
            String raza =  cbRaza.getSelectionModel().getSelectedItem();
            String sexo =cbSexo.getSelectionModel().getSelectedItem();
            String descripcion = txtDescripcion.getText();
            LocalDate localDate = dpFecha.getValue();
            Estado estado =  cbEstado.getSelectionModel().getSelectedItem();

            Animal animal = new Animal(0, nombre, estado, localDate, descripcion, sexo, raza, edad);
            String resultado = animalService.addAnimal(animal);

            if (resultado == null) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Animal");
                alert.setContentText("Animal saved correctly");
                alert.getButtonTypes().setAll(
                        ButtonType.OK,
                        ButtonType.CLOSE
                );
                Optional<ButtonType> respuesta = alert.showAndWait();
                if (respuesta.isPresent() && respuesta.get() == ButtonType.CLOSE) {
                    Stage stage = (Stage) btnCerrar.getScene().getWindow();
                    stage.close();
                }
                valido = true;

            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Data error");
                alert.setContentText(resultado);
                alert.showAndWait();
            }
        }
        if (valido) {
            ventanaAnimales.actualizarTabla();
            limpiar();
        }


    }

    @FXML
    private void editarAnimal() {
        String nombre = txtNombre.getText();
        int edad = Integer.parseInt(txtEdad.getText());
        String raza = (String) cbRaza.getValue();
        String sexo = (String) cbSexo.getValue();
        Estado estado = (Estado) cbEstado.getValue();
        String descripcion = txtDescripcion.getText();
        LocalDate fecha = dpFecha.getValue();

        animalSeleccionado.setNombre(nombre);
        animalSeleccionado.setEdad(edad);
        animalSeleccionado.setRaza(raza);
        animalSeleccionado.setSexo(sexo);
        animalSeleccionado.setEstado(estado);
        animalSeleccionado.setDescripcion(descripcion);
        animalSeleccionado.setFechaIngreso(fecha);

        String resultado = animalService.editarAnimal(animalSeleccionado);
        if (resultado == null) {

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Animal");
            alert.setHeaderText("Modificación realizada con éxito");
            alert.setContentText("¿Qué deseas hacer ahora?");

            ButtonType seguir = new ButtonType("Seguir editando");
            ButtonType salir = new ButtonType("Salir");

            alert.getButtonTypes().setAll(seguir, salir);

            Optional<ButtonType> respuesta = alert.showAndWait();

            ventanaAnimales.actualizarTabla();

            if (respuesta.isPresent() && respuesta.get() == salir) {
                cerrar();
            }

        } else {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(resultado);
            alert.showAndWait();
        }


    }


    @FXML
    private void limpiar() {
        txtNombre.setText("");
        txtEdad.setText("");
        cbRaza.setValue(null);
        txtDescripcion.setText("");
        dpFecha.setValue(null);
        cbSexo.setValue(null);
        cbEstado.setValue(null);
    }

    @FXML
    private void cerrar() {;
        Stage stage = (Stage) btnCerrar.getScene().getWindow();
        stage.close();

    }
@FXML
    public void guardar() {
        if (animalSeleccionado == null) {
            guardarAnimal();
        } else {
            editarAnimal();
        }
    }


}
