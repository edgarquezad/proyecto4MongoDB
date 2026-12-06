package org.example.Controladores;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.Metodos.GestorLogs;

import java.io.IOException;
import java.net.URL;
import java.util.logging.Level;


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
            GestorLogs.logger.log(Level.WARNING, "Erro al cargar la ventanaAnimales");
            throw new RuntimeException(e);

        }


    }


    @FXML
    private void mostrarAdoptantes() {
        URL url =this.getClass().getResource("/Vistas/Adoptante/VentanaAdoptante.fxml");
        if (url == null){

            throw new RuntimeException("Error al cargar la tabla ventanaAdoptantes");
        }
        try {
            FXMLLoader cargarFXML = new FXMLLoader(url);
            Parent contenidoFormularioAnimal = (Parent) cargarFXML.load();

            contenedorContenido.getChildren().setAll(contenidoFormularioAnimal); // altualizamos el contenedor


        } catch (Exception e) {
            throw new RuntimeException(e);
        }



    }

    @FXML
    private void mostrarAdoptados() {
        contenedorContenido.getChildren().clear();
    }


}
