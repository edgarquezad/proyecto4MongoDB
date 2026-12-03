package org.example.Controladores;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.net.URL;


public class VentanaPrincipalController {


    // Elementos de la ventana
    @FXML
    private Label lblTitulo;

    @FXML
    private Label lblDescripcion;

    @FXML
    private VBox contenedorContenido;

    @FXML
    private void mostrarInicio() {

        lblTitulo.setText("¡Bienvenido!");
        lblDescripcion.setText("Selecciona un apartado para comenzar a gestionar los datos.");


    }

    @FXML
    private void mostrarAnimales() {

        URL url = this.getClass().getResource("/Vistas/Animal/VentanaAnimales.fxml");
        if (url == null) {
            throw new RuntimeException("Formulario VentanasAnimale_fxml no econtrada");
        }

        try {
            FXMLLoader cargadorFXML = new FXMLLoader(url);

            Parent contenidoFormularioAnimal = (Parent) cargadorFXML.load();

            contenedorContenido.getChildren().setAll(contenidoFormularioAnimal); // altualizamos el contenedor


        }catch (Exception e){
            throw new RuntimeException(e);
        }


    }


    @FXML
    private void mostrarAdoptantes() {
        contenedorContenido.getChildren().clear();

    }

    @FXML
    private void mostrarAdoptados() {
        contenedorContenido.getChildren().clear();
    }


}
