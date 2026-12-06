package org.example.Metodos;

import org.example.Dao.DaoAdoptante;
import org.example.Modelos.Adoptante;

import java.util.ArrayList;
import java.util.List;

public class AdoptanteService {
    private final DaoAdoptante daoAdoptante = new DaoAdoptante();

    /// /////// Add Adopter  //////////
    public String addAdoptante(Adoptante adoptante) {

        if (adoptante == null) {
            return "no existe ningun adoptante";
        }

        if (adoptante.getNombre() == null || adoptante.getNombre().trim().isEmpty()
                || adoptante.getApellido() == null || adoptante.getApellido().trim().isEmpty()
                || adoptante.getDni() == null || adoptante.getDni().trim().isEmpty()
                || adoptante.getFechaRegistro() == null || adoptante.getTelefono() == null
                || adoptante.getTelefono().trim().isEmpty()) {

            return "los campos Nombre , Apellido ,Fecha de ingreso ,Dni, Telefono son obligatorios ";
        }
        if (!adoptante.getDni().trim().matches("\\d{7}[A-Za-z]")) {
            return "El DNI debe contener 7 números y una letra";
        }
        if (!adoptante.getTelefono().trim().matches("(\\d{9}|0034\\d{9})")) {
            return "El teléfono debe contener 9 números o empezar por 0034 seguido de 9 números";
        }


        if (daoAdoptante.add(adoptante)) {
            return null;
        } else
            return "No se ha podido agregar Adoptante ";


    }

    /// ///////// List of Adopters  //////////

    public List<Adoptante> listaAdoptante() {
        List<Adoptante> adoptantes = daoAdoptante.getAdoptantes();

        if (adoptantes == null || adoptantes.isEmpty()) {
            return new ArrayList<>();
        }

        return adoptantes;
    }

    public String delete(Adoptante adoptante) {
        if (daoAdoptante.delete(adoptante.getDni())) {
            return null;
        } else {
            return "no se ha podido eliminar el usuario";
        }


    }

    /// ///// Edit adopter //////////

    public String editAdoptante(Adoptante adoptante) {

        if (!adoptante.getDni().trim().matches("\\d{7}[A-Za-z]")) {
            return "El DNI debe contener 7 números y una letra";
        }
        if (!adoptante.getTelefono().trim().matches("(\\d{9}|0034\\d{9})")) {
            return "El teléfono debe contener 9 números o empezar por 0034 seguido de 9 números";
        }
        if (daoAdoptante.update(adoptante)) {
            return null;
        } else {
            return "no se ha podido modificar el usaurio";
        }
    }


}
