package org.example.IDao;

import org.example.Modelos.Adoptante;

import java.util.List;

public interface IDaoAdoptante {
    boolean add(Adoptante adoptante);

    boolean delete(String dni);

    Adoptante getAdoptante(String dni);

    List<Adoptante> getAdoptantes();

    boolean update(Adoptante adoptante);
}
