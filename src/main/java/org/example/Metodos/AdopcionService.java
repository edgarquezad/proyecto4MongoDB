package org.example.Metodos;

import org.example.Dao.DaoAdopcion;
import org.example.Modelos.Adopcion;

import java.util.ArrayList;
import java.util.List;

public class AdopcionService {
    private DaoAdopcion daoAdopcion = new DaoAdopcion();


    /// ///Add adopciones ////////
    public String addAdopcion(Adopcion adopcion) {
        if (adopcion == null) {
            return "No se ha ingresado ninguna adopción";
        }
        if (adopcion.getAnimal() == null) {
            return "Es necesario seleccionar un animal";
        }
        if (adopcion.getAdoptante() == null ||
                adopcion.getAdoptante().getDni() == null ||
                adopcion.getAdoptante().getDni().trim().isEmpty()) {
            return "Es necesario seleccionar un adoptante";
        }
        if (adopcion.getFechaSolicitud() == null) {
            return "Es necesario indicar la fecha de solicitud";
        }
        try {
            if (daoAdopcion.add(adopcion)) {
                return null;
            } else {
                return "No se ha podido generar la adopción";
            }
        } catch (Exception e) {
            return "Error al guardar la adopción: " + e.getMessage();
        }
    }


    /// ///List of adopciones ////////

    public List<Adopcion> listaAdopciones() {

        List<Adopcion> adopciones = daoAdopcion.getAdopciones();

        if (adopciones == null || adopciones.isEmpty()) {
            return new ArrayList<>();
        }

        return adopciones;
    }

    /// ///update of adopciones ////////

    public String update(Adopcion adopcion) {
        if (adopcion == null) {
            return "No se ha seleccionado ninguna adopción";
        }
        if (daoAdopcion.update(adopcion)) {
            return null;
        } else {
            return "no se a podido modificar la adopcion";
        }
    }

    /// ///delete of adopciones ////////

    public String delete(Adopcion adopcion) {
        if (adopcion == null) {
            return "no se a seleccionado ninguna adopcion";
        }
        if (daoAdopcion.delete(adopcion.getId())) {
            return null;
        } else {
            return "no se a podido eliminar la adopcion";
        }

    }

    /// ///comprobar si tiene adopciones ////////


    public boolean tieneAdopciones(String dni) {

        return daoAdopcion.existeAdopcionPorDni(dni);
    }

    /// ///comprobar si tiene adopciones ////////

    public boolean tieneAnimales(int id) {

        return daoAdopcion.existeAnimalesPoriD(id);
    }

    /// ///busqueda de adopciones ////////

    public List<Adopcion> busqueda(String busqueda) {

     return daoAdopcion.buscar(busqueda);
    }

}
