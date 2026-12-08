package org.example.Dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.Conexion.conexionBD;
import org.example.IDao.IDaoAdopcion;
import org.example.Modelos.Adopcion;
import org.example.Modelos.Adoptante;
import org.example.Modelos.Animal;
import org.example.Utiles.EstadoAdopcion;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class DaoAdopcion implements IDaoAdopcion {

    private DaoAnimal daoAnimal = new DaoAnimal();
    private DaoAdoptante daoAdoptante = new DaoAdoptante();
    private conexionBD conexion = conexionBD.getInstance();
    private MongoCollection<Document> collectionAdopcion;

    public DaoAdopcion() {
        collectionAdopcion = conexion.getDb().getCollection("Adopcion");
    }

    @Override
    public boolean add(Adopcion adopcion) {
        int id = 1;
        while (collectionAdopcion.find(new Document("id", id)).first() != null) {
            id++;
        }
        Document document = new Document();
        document.append("id", id);
        document.append("idAnimal", adopcion.getAnimal().getId());
        document.append("dniAdoptante", adopcion.getAdoptante().getDni());
        if (adopcion.getFechaResolucion() != null) {
            document.append("fechaResolucion", Date.from(
                    adopcion.getFechaResolucion()
                            .atStartOfDay(ZoneId.systemDefault())
                            .toInstant()
            ));
        } else {
            document.append("fechaResolucion", null);
        }
        document.append("fechaSolicitud", Date.from(adopcion.getFechaSolicitud().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        document.append("estadoAdopcion", adopcion.getEstadoAdopcion().name());

        collectionAdopcion.insertOne(document);
        return true;
    }


    @Override
    public boolean delete(int id) {
        return collectionAdopcion.deleteOne(
                new Document("id", id)
        ).getDeletedCount() > 0;
    }


    @Override
    public List<Adopcion> getAdopciones() {
        List<Adopcion> listaAdopcion = new ArrayList<>();
        for (Document document : collectionAdopcion.find()) {
            Animal animal = null;
            Adoptante adoptante = null;
            for (Animal a : daoAnimal.getAnimales()) {
                if (a.getId() == document.getInteger("idAnimal")) {
                    animal = a;
                    break;
                }
            }
            for (Adoptante a : daoAdoptante.getAdoptantes()) {
                if (Objects.equals(a.getDni(), document.getString("dniAdoptante"))) {
                    adoptante = a;
                    break;
                }
            }
            Date fechaResolucionDocumento = document.getDate("fechaResolucion");

            LocalDate fechaResolucion = null;
            if (fechaResolucionDocumento != null) {
                fechaResolucion = fechaResolucionDocumento.toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
            }
            LocalDate fechaSolicitud = document.getDate("fechaSolicitud")
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();

            Adopcion adopcion = new Adopcion(
                    document.getInteger("id"),
                    animal,
                    adoptante,
                    fechaResolucion,
                    fechaSolicitud,
                    EstadoAdopcion.valueOf(document.getString("estadoAdopcion"))
            );
            listaAdopcion.add(adopcion);
        }

        return listaAdopcion;

    }

    @Override
    public List<Adopcion> buscar(String busqueda) {
        List<Adopcion> list = new ArrayList<>();
        Animal animalEncontrado = null;
        Adoptante dniEncontrado = null;

        for (Animal animal : daoAnimal.getAnimales()) {
            if (animal.getNombre().equals(busqueda.substring(0,1).toUpperCase()+ busqueda.substring(1).toLowerCase())) {
                animalEncontrado = animal;
            }
        }

        for (Adoptante adoptante : daoAdoptante.getAdoptantes()) {
            if (adoptante.getNombre().equals(busqueda.substring(0,1).toUpperCase()+ busqueda.substring(1).toLowerCase())) {
                dniEncontrado = adoptante;
            }
        }
        /// FILTOR DE BUSQUEDA//
        Document filtro = new Document("$or", List.of(
                new Document("idAnimal", animalEncontrado != null ? animalEncontrado.getId() : -1),
                new Document("dniAdoptante", dniEncontrado != null ? dniEncontrado.getDni() : "")
        ));

        // RECUPERAR las adopciones // /


        for (Document document : collectionAdopcion.find(filtro)) {

            Animal animalEncontradoAdopcion = null;
            Adoptante adoptanteEncontradoAdopcion = null;

            for (Animal animal : daoAnimal.getAnimales()) {
                if (animal.getId() == document.getInteger("idAnimal")) {
                    animalEncontradoAdopcion= animal;
                    break;
                }
            }

            for (Adoptante adoptante : daoAdoptante.getAdoptantes()){
                if(adoptante.getDni().equals(document.getString("dniAdoptante"))){
                    adoptanteEncontradoAdopcion=adoptante;
                    break;

                }
            }

                Adopcion adopcion = new Adopcion(
                        document.getInteger("id"),
                        animalEncontradoAdopcion,
                        adoptanteEncontradoAdopcion,
                        document.getDate("fechaResolucion").toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                        document.getDate("fechaSolicitud").toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                        EstadoAdopcion.valueOf(document.getString("estadoAdopcion"))
                );
            list.add(adopcion);
        }
        return list;

    }


    @Override
    public boolean update(Adopcion adopcion) {

        Document documento = new Document();

        documento.append("idAnimal", adopcion.getAnimal().getId());
        documento.append("dniAdoptante", adopcion.getAdoptante().getDni());

        documento.append("fechaSolicitud", Date.from(
                adopcion.getFechaSolicitud()
                        .atStartOfDay(ZoneId.systemDefault())
                        .toInstant()
        ));

        if (adopcion.getFechaResolucion() != null) {
            documento.append("fechaResolucion", Date.from(
                    adopcion.getFechaResolucion()
                            .atStartOfDay(ZoneId.systemDefault())
                            .toInstant()
            ));
        } else {
            documento.append("fechaResolucion", null);
        }

        documento.append("estadoAdopcion", adopcion.getEstadoAdopcion().name());

        return collectionAdopcion.updateOne(
                new Document("id", adopcion.getId()),
                new Document("$set", documento)
        ).getModifiedCount() > 0;
    }

    @Override
    public boolean existeAdopcionPorDni(String dni) {
        return collectionAdopcion.find(
                new Document("dniAdoptante", dni)
        ).first() != null;
    }


    @Override
    public boolean existeAnimalesPoriD(int id) {
        return collectionAdopcion.find(
                new Document("idAnimal", id)
        ).first() != null;
    }

}
