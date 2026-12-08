package org.example.IDao;

import org.example.Modelos.Animal;

import java.util.List;
import java.util.function.BinaryOperator;

public interface IDaoAnimal {


    boolean add(Animal animal);

    boolean delete(int id);


    List<Animal> getAnimales();

    boolean update(Animal animal);

    List<Animal> buscarAnimales(String busqueda);
}
