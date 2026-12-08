package org.example.Metodos;


import com.mongodb.client.MongoDatabase;
import org.example.Conexion.conexionBD;

import java.util.Set;

public class Metadatos {

    private MongoDatabase conexion;

    public Metadatos() {
        conexion = conexionBD.getInstance().getDb();
    }

    public void mostrarMetadatos() {

        System.out.println("BASE DE DATOS: " + conexion.getName());

        System.out.println("\nCOLECCIONES:");

        Set<String> colecciones = conexion.listCollectionNames()
                .into(new java.util.HashSet<>());

        for (String coleccion : colecciones) {
            System.out.println("- " + coleccion);
        }
    }
}