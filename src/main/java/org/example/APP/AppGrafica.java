package org.example.APP;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class AppGrafica extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        URL fxml = AppGrafica.class.getResource("/VentanaPrincipal.fxml");
        if (fxml == null) {
            throw new Exception("Ventana Principal no encontrada");
        }

        FXMLLoader fxmlLoader = new FXMLLoader(fxml);


        Scene scene = new Scene(fxmlLoader.load());

        stage.setTitle("Gestión de proveedores, piezas y proyectos");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
