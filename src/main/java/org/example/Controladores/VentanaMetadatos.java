package org.example.Controladores;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.bson.Document;
import org.example.Conexion.ConexionBD;
import org.example.Modelos.ColectionMetadatos;
import org.example.Modelos.ExportarJson;
import org.example.Modelos.ExportarXML;

import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class VentanaMetadatos {

    @FXML
    private Label lblNombreBD;

    @FXML
    private TableView<ColectionMetadatos> tablaColecciones;

    @FXML
    private TableColumn<ColectionMetadatos, String> colNombreColeccion;

    @FXML
    private TableColumn<ColectionMetadatos, Long> colNumeroDocumentos;

    @FXML
    private Button btnExportarJSON;

    @FXML
    private Button btnExportarXML;
    private final MongoDatabase db = ConexionBD.getInstance().getDb();

    @FXML
    public void initialize() {

        var db = ConexionBD.getInstance().getDb();

        lblNombreBD.setText(db.getName());

        colNombreColeccion.setCellValueFactory(
                new PropertyValueFactory<>("nombreColeccion")
        );

        colNumeroDocumentos.setCellValueFactory(new PropertyValueFactory<>("numeroDocumentos")
        );
        cargarTabla();


    }

    private void cargarTabla() {

        List<ColectionMetadatos> lista = new ArrayList<>();

        for (String nombre : db.listCollectionNames()) {
            MongoCollection<Document> collection = db.getCollection(nombre);
            String name = collection.getNamespace().getCollectionName();
            long numeroDocumentos = collection.countDocuments();

            ColectionMetadatos colectionMetadatos = new ColectionMetadatos(collection, name, numeroDocumentos);

            lista.add(colectionMetadatos);

        }

        tablaColecciones.setItems(FXCollections.observableList(lista));
    }
    @FXML
    private void exportarJSON() {

        boolean exportado = ExportarJson.exportarMetadatos();

        Alert alerta;

        if (exportado) {

            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación JSON");
            alerta.setHeaderText(null);
            alerta.setContentText("Los metadatos se han exportado correctamente a metadatos.json.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar los metadatos.");
        }

        alerta.showAndWait();
    }

    @FXML
    private void exportarXML() {

        boolean exportado = ExportarXML.exportarMetadatos();

        Alert alerta;

        if (exportado) {

            alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Exportación XML");
            alerta.setHeaderText(null);
            alerta.setContentText("Los metadatos se han exportado correctamente a metadatos.xml.");

        } else {

            alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error de exportación");
            alerta.setHeaderText(null);
            alerta.setContentText("No se han podido exportar los metadatos.");
        }

        alerta.showAndWait();
    }
}