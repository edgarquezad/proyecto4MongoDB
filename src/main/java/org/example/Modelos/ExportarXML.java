package org.example.Modelos;

import com.thoughtworks.xstream.XStream;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.example.Conexion.ConexionBD;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExportarXML {

    // MODELOS PARA EXPORTAR METADATOS

    public static class Metadatos {

        private String nombreBD;
        private List<Coleccion> colecciones;

        public Metadatos(String nombreBD, List<Coleccion> colecciones) {
            this.nombreBD = nombreBD;
            this.colecciones = colecciones;
        }
    }

    public static class Coleccion {

        private String nombre;
        private long numeroDocumentos;
        private List<String> indices;

        public Coleccion(String nombre, long numeroDocumentos, List<String> indices) {
            this.nombre = nombre;
            this.numeroDocumentos = numeroDocumentos;
            this.indices = indices;
        }
    }

    // MODELOS PARA EXPORTAR LOS DOCUMENTOS

    public static class DatosXML {

        private List<RegistroXML> registros;

        public DatosXML(List<RegistroXML> registros) {
            this.registros = registros;
        }
    }

    public static class RegistroXML {

        private List<CampoXML> campos;

        public RegistroXML(List<CampoXML> campos) {
            this.campos = campos;
        }
    }

    public static class CampoXML {

        private String nombre;
        private String valor;

        public CampoXML(String nombre, String valor) {
            this.nombre = nombre;
            this.valor = valor;
        }
    }

    // EXPORTAR METADATOS

    public static boolean exportarMetadatos() {

        MongoDatabase db = ConexionBD.getInstance().getDb();

        List<Coleccion> colecciones = new ArrayList<>();

        for (String nombre : db.listCollectionNames()) {

            MongoCollection<Document> collection = db.getCollection(nombre);

            long numeroDocumentos = collection.countDocuments();

            List<String> indices = new ArrayList<>();

            for (Document indice : collection.listIndexes()) {
                indices.add(indice.getString("name"));
            }

            Coleccion coleccion = new Coleccion(nombre, numeroDocumentos, indices);

            colecciones.add(coleccion);
        }

        Metadatos metadatos = new Metadatos(db.getName(), colecciones);

        try {

            XStream xstream = new XStream();

            xstream.alias("metadatos", Metadatos.class);
            xstream.alias("coleccion", Coleccion.class);

            xstream.toXML(metadatos, new FileOutputStream("metadatos.xml"));

            return true;

        } catch (IOException e) {

            return false;
        }
    }

    // EXPORTAR ANIMALES

    public static boolean exportarAnimales() {

        return exportarColeccion("Animales", "animales.xml", "animales", "animal");
    }

    // EXPORTAR ADOPTANTES

    public static boolean exportarAdoptantes() {

        return exportarColeccion("Adoptante", "adoptantes.xml", "adoptantes", "adoptante");
    }

    // EXPORTAR ADOPCIONES

    public static boolean exportarAdopciones() {

        return exportarColeccion("Adopcion", "adopciones.xml", "adopciones", "adopcion");
    }


    private static boolean exportarColeccion(
            String nombreColeccion,
            String nombreArchivo,
            String aliasRaiz,
            String aliasRegistro) {

        MongoDatabase db = ConexionBD.getInstance().getDb();

        MongoCollection<Document> collection = db.getCollection(nombreColeccion);

        List<RegistroXML> registros = new ArrayList<>();

        for (Document documento : collection.find()) {

            List<CampoXML> campos = new ArrayList<>();

            for (String nombreCampo : documento.keySet()) {

                Object valor = documento.get(nombreCampo);

                String valorTexto;

                if (valor == null) {
                    valorTexto = "";
                } else if (valor instanceof Document) {
                    valorTexto = ((Document) valor).toJson();
                } else {
                    valorTexto = valor.toString();
                }

                CampoXML campo = new CampoXML(nombreCampo, valorTexto);

                campos.add(campo);
            }

            RegistroXML registro = new RegistroXML(campos);

            registros.add(registro);
        }

        DatosXML datos = new DatosXML(registros);

        try {

            XStream xstream = new XStream();

            xstream.alias(aliasRaiz, DatosXML.class);
            xstream.alias(aliasRegistro, RegistroXML.class);
            xstream.alias("campo", CampoXML.class);

            xstream.allowTypes(new Class[]{
                    DatosXML.class,
                    RegistroXML.class,
                    CampoXML.class,
                    ArrayList.class,
                    String.class
            });

            xstream.toXML(datos, new FileOutputStream(nombreArchivo));

            return true;

        } catch (IOException e) {

            return false;
        }
    }
}