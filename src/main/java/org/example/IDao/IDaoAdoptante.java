package org.example.IDao;

import org.example.Modelos.Adoptante;

import java.util.List;

public interface IDaoAdoptante {
    boolean add(Adoptante adoptante);

    boolean delete(String dni);


    List<Adoptante>getBuscar(String busqueda);

    List<Adoptante> getAdoptantes();

    boolean update(Adoptante adoptante);
}
