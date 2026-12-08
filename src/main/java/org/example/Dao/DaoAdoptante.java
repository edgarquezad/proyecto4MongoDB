package org.example.Dao;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.Conexion.conexionBD;
import org.example.IDao.IDaoAdoptante;
import org.example.Modelos.Adoptante;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class DaoAdoptante implements IDaoAdoptante {
    private MongoCollection<Document> collectionAdoptante;

    public DaoAdoptante() {
        collectionAdoptante = conexionBD.getInstance().getDb().getCollection("Adoptante");
    }

    /// /////////// Add /////
    @Override
    public boolean add(Adoptante adoptante) {
        int id = 1;
        while (collectionAdoptante.find(new Document("id", id)).first() != null) {
            id++;
        }
        Document document = new Document();
        document.append("dni", adoptante.getDni());
        document.append("nombre", adoptante.getNombre());
        document.append("apellido", adoptante.getApellido());
        document.append("telefono", adoptante.getTelefono());
        document.append("direccion", adoptante.getDireccion());
        document.append("email", adoptante.getEmail());
        document.append("fechaRegistro", Date.from(adoptante.getFechaRegistro().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        document.append("preferenciasAdopcion", adoptante.getPreferenciaAdopcion());
        collectionAdoptante.insertOne(document);

        return true;
    }

    /// ////////// Delete ///////////7

    @Override
    public boolean delete(String dni) {
        Document filtro = new Document("dni", dni);

        return collectionAdoptante.deleteOne(filtro).getDeletedCount() > 0;
    }



    @Override
    public List<Adoptante> getBuscar(String busqueda) {
        //$regex: permite buscar coincidencias parciales.
        //$options: "i": ignora  diferencias entre mayúsculas y minúsculas.
        List<Adoptante> list = new ArrayList<>();
        Document filtro = new Document("$or", List.of(
                new Document("nombre", new Document("$regex", busqueda).append("$options", "i")),
                new Document("dni", new Document("$regex", busqueda).append("$options", "i")),
                new Document("telefono", new Document("$regex", busqueda))

        ));

        for (Document document : collectionAdoptante.find(filtro)) {
            Adoptante adoptante = new Adoptante(
                    document.getString("dni"),
                    document.getString("nombre"),
                    document.getString("apellido"),
                    document.getString("telefono"),
                    document.getString("direccion"),
                    document.getString("email"),
                    document.getDate("fechaRegistro").toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                    document.getString("preferenciaAdopcion")
            );
            list.add(adoptante);

        }


        return list;
    }


    /// //////////////// List of Adopters /////////////
    @Override
    public List<Adoptante> getAdoptantes() {
        List<Adoptante> listaAdoptantes = new ArrayList<>();

        for (Document document : collectionAdoptante.find()) {
            Adoptante adoptante = new Adoptante(

                    document.getString("dni"),
                    document.getString("nombre"),
                    document.getString("apellido"),
                    document.getString("telefono"),
                    document.getString("direccion"),
                    document.getString("email"),
                    document.getDate("fechaRegistro").toInstant().atZone(ZoneId.systemDefault()).toLocalDate(),
                    document.getString("preferenciasAdopcion"));
            listaAdoptantes.add(adoptante);


        }
        return listaAdoptantes;

    }

    @Override
    public boolean update(Adoptante adoptante) {

        Document documento = new Document();
        documento.append("dni", adoptante.getDni());
        documento.append("nombre", adoptante.getNombre());
        documento.append("apellido", adoptante.getApellido());
        documento.append("telefono", adoptante.getTelefono());
        documento.append("direccion", adoptante.getDireccion());
        documento.append("email", adoptante.getEmail());
        documento.append("fechaRegistro", Date.from(adoptante.getFechaRegistro().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        documento.append("preferenciasAdopcion", adoptante.getPreferenciaAdopcion());


       /* return collectionAdoptante.updateOne(new Document("$or", Arrays.asList
                        (new Document("dni", adoptante.getDni()),
                                new Document("nombre", adoptante.getNombre()))),
                new Document("$set", documento)).getModifiedCount() > 0;*/

        return collectionAdoptante.updateOne(
                new Document("dni", adoptante.getDni()),
                new Document("$set", documento)
        ).getModifiedCount() > 0;


    }
}
