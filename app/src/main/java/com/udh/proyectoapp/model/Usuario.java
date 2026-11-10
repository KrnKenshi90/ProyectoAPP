package com.udh.proyectoapp.model;

// Representa la información del vecino autenticado en la plataforma
public class Usuario {

    private String nombre;
    private final String correo;
    private final String barrio;
    private String descripcion;
    private final double reputacion;
    private final int totalValoraciones;
    private final boolean verificado;

    // Constructor para inicializar los datos del perfil del vecino
    public Usuario(String nombre, String correo, String barrio, String descripcion,
                   double reputacion, int totalValoraciones, boolean verificado) {
        this.nombre = nombre;
        this.correo = correo;
        this.barrio = barrio;
        this.descripcion = descripcion;
        this.reputacion = reputacion;
        this.totalValoraciones = totalValoraciones;
        this.verificado = verificado;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCorreo() { return correo; }
    public String getBarrio() { return barrio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public double getReputacion() { return reputacion; }
    public int getTotalValoraciones() { return totalValoraciones; }
    public boolean isVerificado() { return verificado; }
}
