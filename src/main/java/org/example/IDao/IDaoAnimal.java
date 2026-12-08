package org.example.IDao;

import org.example.Modelos.Animal;

import java.util.List;

public interface IDaoAnimal {


    boolean add(Animal animal);

    boolean delete(int id);

    List<String> obtenerNombres();

    List<Animal> getAnimales();

    boolean update(Animal animal);

    List<Animal> buscarAnimales(String busqueda);
}
