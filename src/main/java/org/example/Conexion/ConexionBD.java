package org.example.Conexion;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionBD {
    private static ConexionBD instancia;

    private MongoClient mongo;
    private MongoDatabase db;

    private ConexionBD() {
        mongo = MongoClients.create("mongodb://localhost:27017");
        db = mongo.getDatabase("BDGestionRefugio");
    }

    public static ConexionBD getInstance() {
        if (instancia == null) {
            instancia = new ConexionBD();
        }
        return instancia;
    }

    public MongoDatabase getDb() {
        return db;
    }

    public MongoClient getMongo() {
        return mongo;
    }
}
