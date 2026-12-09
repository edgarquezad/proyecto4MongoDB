package org.example.Modelos;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.Conexion.ConexionBD;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExportarJson {

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    // EXPORTAR METADATOS

    public static boolean exportarMetadatos() {

        MongoDatabase db = ConexionBD.getInstance().getDb();

        Document metadatos = new Document();

        metadatos.append("nombreBD", db.getName());

        List<Document> colecciones = new ArrayList<>();

        for (String nombre : db.listCollectionNames()) {

            MongoCollection<Document> collection = db.getCollection(nombre);

            Document datosColeccion = new Document();

            datosColeccion.append("nombreColeccion", nombre);
            datosColeccion.append("numeroDocumentos", collection.countDocuments());

            List<Document> indices = new ArrayList<>();

            for (Document indice : collection.listIndexes()) {

                Document datosIndice = new Document();

                datosIndice.append("nombreIndice", indice.getString("name"));

                Document camposIndice = (Document) indice.get("key");

                datosIndice.append("campos", camposIndice);
                datosIndice.append("tipo", camposIndice.toJson());

                indices.add(datosIndice);
            }

            datosColeccion.append("indices", indices);

            colecciones.add(datosColeccion);
        }

        metadatos.append("colecciones", colecciones);

        try (FileWriter writer = new FileWriter("metadatos.json")) {

            gson.toJson(metadatos, writer);

            return true;

        } catch (IOException e) {

            return false;
        }
    }

    // EXPORTAR ANIMALES

    public static boolean exportarAnimales() {

        return exportarColeccion("Animales", "animales.json");
    }

    // EXPORTAR ADOPTANTES

    public static boolean exportarAdoptantes() {

        return exportarColeccion("Adoptante", "adoptantes.json");
    }

    // EXPORTAR ADOPCIONES

    public static boolean exportarAdopciones() {

        return exportarColeccion("Adopcion", "adopciones.json");
    }



    private static boolean exportarColeccion(String nombreColeccion, String nombreArchivo) {

        MongoDatabase db = ConexionBD.getInstance().getDb();

        MongoCollection<Document> collection = db.getCollection(nombreColeccion);

        List<Map<String, Object>> datos = new ArrayList<>();

        for (Document documento : collection.find()) {

            Map<String, Object> datosDocumento = documento;

            datos.add(datosDocumento);
        }

        try (FileWriter writer = new FileWriter(nombreArchivo)) {

            gson.toJson(datos, writer);

            return true;

        } catch (IOException e) {

            return false;
        }
    }
}