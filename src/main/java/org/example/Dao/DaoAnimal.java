package org.example.Dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.Conexion.conexionBD;
import org.example.IDao.IDaoAnimal;
import org.example.Metodos.AdopcionService;
import org.example.Modelos.Animal;
import org.example.Utiles.Estado;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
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

        int id = 1;
        while (collectionAnimal.find(new Document("id", id)).first() != null) {
            id++;
        }
        Document document = new Document();
        document.append("id", id);
        document.append("nombre", animal.getNombre());
        document.append("edad", animal.getEdad());
        document.append("sexo", animal.getSexo());
        document.append("descripcion", animal.getDescripcion());
        document.append("fecha", Date.from(
                animal.getFechaIngreso()
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
        ));
        document.append("estado", animal.getEstado().name());
        document.append("raza", animal.getRaza());
        collectionAnimal.insertOne(document);

        return true;

    }

    @Override
    public boolean delete(int id) {
        return collectionAnimal.deleteOne(
                new Document("id", id)
        ).getDeletedCount() > 0;

    }


    @Override
    public List<Animal> getAnimales() {


        List<Animal> animales = new ArrayList<>();

        for (Document document : collectionAnimal.find()) {

            Animal animal = new Animal(
                    document.getInteger("id"),
                    document.getString("nombre"),
                    Estado.valueOf(document.getString("estado")),
                    document.getDate("fecha").toInstant()
                            .atZone(ZoneId.systemDefault())
                            .toLocalDate(),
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

    public boolean update(Animal animal) {

        Document documento = new Document();

        documento.append("nombre", animal.getNombre());
        documento.append("edad", animal.getEdad());
        documento.append("raza", animal.getRaza());
        documento.append("sexo", animal.getSexo());
        documento.append("fecha", java.util.Date.from(
                animal.getFechaIngreso()
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
        ));
        documento.append("descripcion", animal.getDescripcion());
        documento.append("estado", animal.getEstado().name());

        return collectionAnimal.updateOne(
                new Document("id", animal.getId()),
                new Document("$set", documento)
        ).getModifiedCount() > 0;

    }

    @Override
    public List<Animal> buscarAnimales(String busqueda) {

        List<Animal> animals = new ArrayList<>();

        Document filtro;
        try {
            int id = Integer.parseInt(busqueda);
            filtro = new Document("id", id);

        } catch (Exception e) {
            filtro = new Document("nombre", new Document("$regex", busqueda));
        }

        for (Document documento : collectionAnimal.find(filtro)) {

            Animal animal = new Animal(
                    documento.getInteger("id"),
                    documento.getString("nombre"),
                    Estado.valueOf(documento.getString("estado")),
                    documento.getDate("fecha").toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                    documento.getString("descripcion"),
                    documento.getString("sexo"),
                    documento.getString("raza"),
                    documento.getInteger("edad"));
            animals.add(animal);

        }
        return animals;
    }
    @Override
    public List<String> obtenerNombres() {
        List<String> nombres = new ArrayList<>();

        for (Document document : collectionAnimal.find()) {
            nombres.add(document.getString("nombre"));
        }

        return nombres;
    }
}
