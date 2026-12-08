package org.example.Metodos;

import org.example.Dao.DaoAnimal;
import org.example.Modelos.Animal;

import java.util.ArrayList;
import java.util.List;


public class AnimalService {

    private DaoAnimal daoAnimal= new DaoAnimal();
    private final AdopcionService adopcionService= new AdopcionService();


    public List<Animal> obtenerTodos() {

        return daoAnimal.getAnimales();
    }

    ///Añadir Animal//
    public String addAnimal(Animal animal) {
        if (animal == null) {
            return "El animal no se ha creado";
        }

        if (animal.getNombre() == null || animal.getNombre().trim().isEmpty()) {
            return "el campo nombre no puede estar vacio";
        }

        if (animal.getEdad() <= 0 || animal.getEdad() >= 18) {
            return "la edad no puede ser menor que '0' ni mayor que 18 ";
        }

        if (animal.getFechaIngreso() == null) {
            return "Se debe indicar la fecha de ingreso";
        }

        if (animal.getSexo() == null || animal.getSexo().trim().isEmpty()) {
            return "The sex fiel cannon be empty";
        }

        if (animal.getRaza() == null || animal.getRaza().trim().isEmpty()) {
            return "You must select one of the following";
        }

        if (animal.getEstado() == null) {
            return "You must select one of the states";

        }
        if (daoAnimal.add(animal)) {
            return null;

        } else {
            return "El animal no se pudo guardas";
        }

    }
    ///Editar Animal//
    public String editarAnimal(Animal animal) {

        if (animal == null) {
            return "no se ha recibido ningun animal";
        }
        if (animal.getEdad() <= 0 || animal.getEdad() >= 18) {
            return "La edad debe estar entre 1 y 17 años";
        }


        if (daoAnimal.update(animal)) {
            return null;
        } else
            return "no se a podido modificar el animal";

    }


    ///Eliminar Animal//
    public String delete(Animal animal) {
        if (animal == null){
            return "no se ha seleccionado ningun animal";
        }
        if(adopcionService.tieneAnimales(animal.getId())){
            return "No se puede eliminar el animal porque tiene adopciones asociadas";
        }

        if (daoAnimal.delete(animal.getId())) {
            return null;
        } else
            return "No se a eliminado el animal ";

    }


    ///Obtener busqueda//
    public List<Animal>busqueda (String busqueda){
        if (busqueda == null || busqueda.trim().isEmpty()){
            return new ArrayList<>(); //devolvemos una lista vacia
        }

        return daoAnimal.buscarAnimales(busqueda.trim());
    }


}
