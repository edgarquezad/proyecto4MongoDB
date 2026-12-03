package org.example.Controladores;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import org.example.Metodos.AnimalService;
import org.example.Modelos.Animal;
import org.example.Modelos.Estado;
import java.sql.Date;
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
    private ComboBox cbSexo;
    @FXML
    private ComboBox cbRaza;
    @FXML
    private TextArea txtDescripcion;
    @FXML
    private DatePicker dpFecha;
    @FXML
    private ComboBox cbEstado;


    AnimalService animalService = new AnimalService();
    private VentanaAnimales animales;


    public void setventaAnimales(VentanaAnimales ventanaAnimales) {
        this.animales = ventanaAnimales;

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
    private void guardar() {

        boolean valido = false;
        int edad = 0;

        if (!valido) {
            if (!txtEdad.getText().trim().isEmpty()) {
                edad = Integer.parseInt(txtEdad.getText());
            }

            String nombre = txtNombre.getText();
            String raza = (String) cbRaza.getSelectionModel().getSelectedItem();
            String sexo = (String) cbSexo.getSelectionModel().getSelectedItem();
            String descripcion = txtDescripcion.getText();
            LocalDate localDate = dpFecha.getValue();
            Date fecha = localDate == null ? null : Date.valueOf(localDate);
            Estado estado = (Estado) cbEstado.getSelectionModel().getSelectedItem();

            Animal animal = new Animal(0, nombre, estado, fecha, descripcion, sexo, raza, edad);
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
            animales.cargarTabla();
            limpiar();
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
    private void cerrar(ActionEvent event) {
        Button btnCerrar = (Button) event.getSource();
        Stage stage = (Stage) btnCerrar.getScene().getWindow();
        stage.close();

    }

}
