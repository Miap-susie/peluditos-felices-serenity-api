package com.peluditosfelices.models;

public class Usuario {
    private String numeroIdentificacion;
    private String nombre;
    private String correo;

    public Usuario(String numeroIdentificacion, String nombre, String correo) {
        this.numeroIdentificacion = numeroIdentificacion;
        this.nombre = nombre;
        this.correo = correo;
    }

    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
}
