package org.example.Modelos;

import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class ColectionMetadatos {
    private MongoCollection<Document> collection;  // objeto completo db
    private long numeroDocumentos;
    private String nombreColeccion;


    public ColectionMetadatos(MongoCollection<Document> collection, String nombreColeccion, long numeroDocumentos) {
        this.collection = collection;
        this.nombreColeccion = nombreColeccion;
        this.numeroDocumentos = numeroDocumentos;
    }

    public MongoCollection<Document> getCollection() {
        return collection;
    }

    public void setCollection(MongoCollection<Document> collection) {
        this.collection = collection;
    }

    public String getNombreColeccion() {
        return nombreColeccion;
    }

    public void setNombreColeccion(String nombreColeccion) {
        this.nombreColeccion = nombreColeccion;
    }

    public long getNumeroDocumentos() {
        return numeroDocumentos;
    }

    public void setNumeroDocumentos(long numeroDocumentos) {
        this.numeroDocumentos = numeroDocumentos;
    }
}