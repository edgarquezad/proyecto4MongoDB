package org.example.Modelos;

import java.time.LocalDate;

public class Adoptante {
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;
    private String email;
    private LocalDate fechaRegistro;
    private String preferenciasAdopcion;

    public Adoptante(String dni, String nombre, String apellido, String telefono, String direccion, String email, LocalDate fechaRegistro, String preferenciasAdopcion) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
        this.preferenciasAdopcion = preferenciasAdopcion;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getPreferenciasAdopcion() {
        return preferenciasAdopcion;
    }

    public void setPreferenciasAdopcion(String preferenciasAdopcion) {
        this.preferenciasAdopcion = preferenciasAdopcion;
    }

    @Override
    public String toString() {
        return "Adoptante{" +
                "dni='" + dni + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellido='" + apellido + '\'' +
                ", telefono=" + telefono +
                ", direccion='" + direccion + '\'' +
                ", email='" + email + '\'' +
                ", fechanaRegistro=" + fechaRegistro +
                ", preferenciasAdopcion='" + preferenciasAdopcion + '\'' +
                '}';
    }
}
