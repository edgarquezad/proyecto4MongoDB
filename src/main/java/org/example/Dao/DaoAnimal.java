package org.example.Dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.Conexion.conexionBD;
import org.example.IDao.IDaoAnimal;
import org.example.Modelos.Animal;
import org.example.Modelos.Estado;

import javax.xml.crypto.dom.DOMCryptoContext;
import java.util.ArrayList;
import java.util.List;

public class DaoAnimal implements IDaoAnimal {
    private MongoCollection<Document> collectionAnimal;

    public DaoAnimal() {
        collectionAnimal = conexionBD.getInstance()
                .getDb()
                .getCollection("Animales");
    }


    @Override
    public boolean add(Animal animal) {
        try {
            int id = (int)collectionAnimal.countDocuments()+1;
            animal.setId(id);

            Document document = new Document();
            document.append("id", id);
            document.append("nombre", animal.getNombre());
            document.append("edad", animal.getEdad());
            document.append("sexo", animal.getSexo());
            document.append("descripcion", animal.getDescripcion());
            document.append("fecha", animal.getFechaIngreso());
            document.append("estado", animal.getEstado());
            document.append("raza", animal.getRaza());
            collectionAnimal.insertOne(document);

            return true;
        } catch (Exception e) {
            return false;
        }

    }

    @Override
    public int delete(int id) {
        return 0;
    }

    @Override
    public Animal getAnimal(int id) {
        return null;
    }

    @Override
    public List<Animal> getAnimales() {

        List<Animal> animales = new ArrayList<>();

        for (Document document : collectionAnimal.find()) {

            Animal animal = new Animal(
                    document.getInteger("id"),
                    document.getString("nombre"),
                    Estado.valueOf(document.getString("estado")),
                    document.getDate("fecha"),
                    document.getString("descripcion"),
                    document.getString("sexo"),
                    document.getString("raza"),
                    document.getInteger("edad")
            );

            animales.add(animal);
        }

        return animales;

    }

    @Override
    public int update(Animal animal) {
        return 0;
    }
}
