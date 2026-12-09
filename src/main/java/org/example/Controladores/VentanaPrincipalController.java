package org.example.Controladores;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.Metodos.GestorLogs;
import org.example.Utiles.URLS;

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
        contenedorContenido.getChildren().clear();

        lblTitulo.setText("¡Bienvenido!");
        lblDescripcion.setText("Selecciona un apartado para comenzar a gestionar los datos.");

        contenedorContenido.getChildren().setAll(lblTitulo, lblDescripcion);
    }

    @FXML
    private void mostrarAnimales() {

        URL url = this.getClass().getResource(URLS.VentanaAnimales);
        if (url == null) {
            throw new RuntimeException("Formulario VentanasAnimales_fxml no econtrada");

        }

        try {
            FXMLLoader cargadorFXML = new FXMLLoader(url);

            Parent contenidoFormularioAnimal = (Parent) cargadorFXML.load();

            contenedorContenido.getChildren().setAll(contenidoFormularioAnimal); // altualizamos el contenedor


        } catch (Exception e) {
            String mensaje = "Erro al cargar la ventanaAnimales";
            GestorLogs.logger.log(Level.WARNING, mensaje);
            System.out.printf(mensaje);

        }


    }


    @FXML
    private void mostrarAdoptantes() {
        URL url = this.getClass().getResource(URLS.VentanaAdoptante);
        if (url == null) {

            throw new RuntimeException("No se encontró el archivo FXML del formulario de adoptante");
        }
        try {
            FXMLLoader cargarFXML = new FXMLLoader(url);
            Parent contenidoFormularioAnimal = (Parent) cargarFXML.load();

            contenedorContenido.getChildren().setAll(contenidoFormularioAnimal); // altualizamos el contenedor


        } catch (Exception e) {
            String mensaje = "No se pudo cargat la venta Adoptante";
            GestorLogs.logger.log(Level.SEVERE, mensaje);
            System.out.println(mensaje);
        }

    }


    @FXML
    private void mostrarAdopciones() {
        URL url = getClass().getResource(URLS.VentanaAdopcion);
        if (url == null) {
            throw new RuntimeException("No se encontró el archivo FXML del formulario de adopción");
        }
        try {
            FXMLLoader cargarFXML = new FXMLLoader(url);
            Parent cargarVentanaAdopcion = cargarFXML.load();
            contenedorContenido.getChildren().setAll(cargarVentanaAdopcion);


        } catch (Exception e) {
            String mensaje = "No se pudo cargar la venta Adopcion";
            GestorLogs.logger.log(Level.SEVERE, mensaje, e);
            System.out.println(mensaje);
        }
    }

    @FXML
    private void mostrarMetadatos(){
        URL url = getClass().getResource(URLS.VentanaMetadatos);
        if (url == null) {
            throw new RuntimeException("No se encontró el archivo FXML del formulario Metadatos");
        }
        try {
            FXMLLoader cargarFMXL= new FXMLLoader(url);
            Parent cargarVentanaMetadatos = cargarFMXL.load();
            contenedorContenido.getChildren().setAll(cargarVentanaMetadatos);


        }catch (Exception e){
            String mensaje = "No se pudo cargar la ventana Metadatos";
            GestorLogs.logger.log(Level.SEVERE, mensaje, e);
            System.out.println(mensaje);

        }


    }
}
