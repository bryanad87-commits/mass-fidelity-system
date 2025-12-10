package com.massfidelity.controller;

import com.massfidelity.service.CompraService;
import com.massfidelity.model.Compra;
import com.massfidelity.model.Cliente;
import com.massfidelity.model.Producto;
import java.util.List;

public class CompraController {
    private CompraService compraService;
    
    public CompraController() {
        this.compraService = new CompraService();
    }
    
    public boolean registrarCompra(Compra compra) {
        return compraService.registrarCompra(compra);
    }
    
    public List<Compra> obtenerHistorialCompras(int clienteId) {
        return compraService.obtenerComprasPorCliente(clienteId);
    }
    
    public List<Producto> obtenerProductosDisponibles() {
        return compraService.obtenerProductosDisponibles();
    }
    
    public Cliente buscarClientePorDni(String dni) {
        return compraService.buscarClientePorDni(dni);
    }
}