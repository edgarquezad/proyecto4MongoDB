package org.example.Modelos;

import org.example.Utiles.EstadoAdopcion;

import java.time.LocalDate;
import java.util.Date;

public class Adopcion {
    private int id;
    private Animal animal;
    private Adoptante adoptante;
    private LocalDate fechaResolucion;
    private LocalDate fechaSolicitud;
    private EstadoAdopcion estadoAdopcion;

    public Adopcion(int id, Animal animal, Adoptante adoptante, LocalDate fechaResolucion, LocalDate fechaSolicitud, EstadoAdopcion estadoAdopcion) {
        this.id = id;
        this.animal = animal;
        this.adoptante = adoptante;
        this.fechaResolucion = fechaResolucion;
        this.fechaSolicitud = fechaSolicitud;
        this.estadoAdopcion = estadoAdopcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Animal getAnimal() {
        return animal;
    }

    public void setAnimal(Animal animal) {
        this.animal = animal;
    }


    public Adoptante getAdoptante() {
        return adoptante;
    }

    public void setAdoptante(Adoptante adoptante) {
        this.adoptante = adoptante;
    }

    public LocalDate getFechaResolucion() {
        return fechaResolucion;
    }

    public void setFechaResolucion(LocalDate fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public void setFechaSolicitud(LocalDate fechaSolicitud) {
        this.fechaSolicitud = fechaSolicitud;
    }

    public EstadoAdopcion getEstadoAdopcion() {
        return estadoAdopcion;
    }



    public void setEstadoAdopcion(EstadoAdopcion estadoAdopcion) {
        this.estadoAdopcion = estadoAdopcion;

    }
}
