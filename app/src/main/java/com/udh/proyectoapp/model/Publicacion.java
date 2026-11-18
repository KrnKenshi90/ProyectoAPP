package com.udh.proyectoapp.model;

import java.io.Serializable;

// Representa una publicación de artículo o servicio ofrecido por un vecino en la comunidad
public class Publicacion implements Serializable {

    private final String id;
    private final String titulo;
    private final String descripcion;
    private final String categoria;
    private final Modalidad modalidad;
    private final String estadoConservacion;
    private final EstadoPublicacion estado;
    private final String propietario;
    private final double reputacionPropietario;
    private final int distanciaMetros;
    private final int duracionMaxDias;

    // Constructor principal para inicializar todos los atributos de la publicacion
    public Publicacion(String id, String titulo, String descripcion, String categoria,
                       Modalidad modalidad, String estadoConservacion, EstadoPublicacion estado,
                       String propietario, double reputacionPropietario,
                       int distanciaMetros, int duracionMaxDias) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.modalidad = modalidad;
        this.estadoConservacion = estadoConservacion;
        this.estado = estado;
        this.propietario = propietario;
        this.reputacionPropietario = reputacionPropietario;
        this.distanciaMetros = distanciaMetros;
        this.duracionMaxDias = duracionMaxDias;
    }

    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getCategoria() { return categoria; }
    public Modalidad getModalidad() { return modalidad; }
    public String getEstadoConservacion() { return estadoConservacion; }
    public EstadoPublicacion getEstado() { return estado; }
    public String getPropietario() { return propietario; }
    public double getReputacionPropietario() { return reputacionPropietario; }
    public int getDistanciaMetros() { return distanciaMetros; }
    public int getDuracionMaxDias() { return duracionMaxDias; }

    // Regla de negocio en el modelo: verifica si la publicación se encuentra disponible
    public boolean estaDisponible() {
        return estado == EstadoPublicacion.DISPONIBLE;
    }

    // Regla de negocio en el modelo: valida que los datos esenciales cumplan los criterios de la comunidad
    public boolean esValida() {
        return titulo != null && !titulo.trim().isEmpty() &&
                categoria != null && !categoria.trim().isEmpty() &&
                propietario != null && !propietario.trim().isEmpty();
    }

    // Regla de negocio en el modelo: valida las restricciones según la modalidad de compartir
    public boolean cumpleReglaModalidad() {
        if (modalidad == Modalidad.PRESTAMO) {
            return duracionMaxDias >= 0;
        }
        return true;
    }
}
