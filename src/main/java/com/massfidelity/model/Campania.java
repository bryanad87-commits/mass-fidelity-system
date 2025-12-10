package com.massfidelity.model;

import java.util.Date;

public class Campania {
    private int id;
    private String nombre;
    private String descripcion;
    private Date fechaInicio;
    private Date fechaFin;
    private boolean activa;
    private int puntosExtra;
    private Date fechaCreacion;
    
    // Constructores
    public Campania() {}
    
    public Campania(String nombre, String descripcion, Date fechaInicio, Date fechaFin, int puntosExtra) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.puntosExtra = puntosExtra;
        this.activa = false;
        this.fechaCreacion = new Date();
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public Date getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(Date fechaInicio) { this.fechaInicio = fechaInicio; }
    
    public Date getFechaFin() { return fechaFin; }
    public void setFechaFin(Date fechaFin) { this.fechaFin = fechaFin; }
    
    public boolean isActiva() { return activa; }
    public void setActiva(boolean activa) { this.activa = activa; }
    
    public int getPuntosExtra() { return puntosExtra; }
    public void setPuntosExtra(int puntosExtra) { this.puntosExtra = puntosExtra; }
    
    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    
    // Método para verificar si la campaña está vigente
    public boolean isVigente() {
        Date ahora = new Date();
        return activa && fechaInicio != null && fechaFin != null &&
               ahora.after(fechaInicio) && ahora.before(fechaFin);
    }
    
    @Override
    public String toString() {
        return nombre + (activa ? " (ACTIVA)" : " (INACTIVA)");
    }
}