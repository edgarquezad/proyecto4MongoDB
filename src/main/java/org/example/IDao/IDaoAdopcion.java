package org.example.IDao;

import org.example.Modelos.Adopcion;

import java.util.List;

public interface IDaoAdopcion {

    boolean add(Adopcion adopcion);


    boolean delete(int id);

    boolean existeAdopcionPorDni(String dni);

    boolean existeAnimalesPoriD(int id);

    List<Adopcion> getAdopciones();
    List<Adopcion> buscar(String busqueda);
    boolean update(Adopcion adopcion);
}
