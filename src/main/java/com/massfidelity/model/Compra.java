package com.massfidelity.model;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;

public class Compra {
    private int id;
    private Cliente cliente;
    private Date fechaCompra;
    private double montoTotal;
    private int puntosObtenidos;
    private List<DetalleCompra> detalles;

    // Constructores
    public Compra() {
        this.detalles = new ArrayList<>();
    }

    public Compra(Cliente cliente) {
        this();
        this.cliente = cliente;
        this.fechaCompra = new Date();
        this.montoTotal = 0.0;
        this.puntosObtenidos = 0;
    }

    private int calcularPuntos(double monto) {
        return (int) (monto / 10); // 1 punto por cada S/10
    }

    // Método para agregar productos a la compra
    public void agregarProducto(Producto producto, int cantidad) {
        DetalleCompra detalle = new DetalleCompra(producto, cantidad);
        detalle.setCompra(this);
        this.detalles.add(detalle);
        calcularTotal();
    }

    private void calcularTotal() {
        this.montoTotal = 0.0;
        for (DetalleCompra detalle : detalles) {
            this.montoTotal += detalle.getSubtotal();
        }
        this.puntosObtenidos = calcularPuntos(montoTotal);
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    
    public Date getFechaCompra() { return fechaCompra; }
    public void setFechaCompra(Date fechaCompra) { this.fechaCompra = fechaCompra; }
    
    public double getMontoTotal() { return montoTotal; }
    public void setMontoTotal(double montoTotal) { 
        this.montoTotal = montoTotal;
        this.puntosObtenidos = calcularPuntos(montoTotal);
    }
    
    public int getPuntosObtenidos() { return puntosObtenidos; }
    public void setPuntosObtenidos(int puntosObtenidos) { this.puntosObtenidos = puntosObtenidos; }
    
    public List<DetalleCompra> getDetalles() { return detalles; }
    public void setDetalles(List<DetalleCompra> detalles) { 
        this.detalles = detalles;
        calcularTotal();
    }

    public void mostrarDetalles() {
        System.out.println("\n📋 DETALLES DE COMPRA:");
        for (DetalleCompra detalle : detalles) {
            System.out.println("  - " + detalle);
        }
        System.out.println("💵 TOTAL: S/" + montoTotal);
        System.out.println("🎯 PUNTOS OBTENIDOS: " + puntosObtenidos);
    }

    @Override
    public String toString() {
        return String.format("Compra #%d | Cliente: %s %s | Monto: S/%.2f | Puntos: %d", 
            id, cliente.getNombre(), cliente.getApellido(), montoTotal, puntosObtenidos);
    }
}