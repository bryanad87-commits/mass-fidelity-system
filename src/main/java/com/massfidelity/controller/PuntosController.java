package com.massfidelity.controller;

import com.massfidelity.service.PuntosService;
import com.massfidelity.service.ClienteService;
import com.massfidelity.model.Cliente;

public class PuntosController {
    private PuntosService puntosService;
    private ClienteService clienteService;
    
    public PuntosController() {
        this.puntosService = new PuntosService();
        this.clienteService = new ClienteService();
    }
    
    // Método para consultar puntos por ID de cliente
    public int consultarPuntos(int clienteId) {
        return puntosService.consultarPuntos(clienteId);
    }
    
    // Método para consultar puntos por objeto Cliente (si lo necesitas)
    public int consultarPuntos(Cliente cliente) {
        return puntosService.consultarPuntos(cliente.getId());
    }
    
    public void acumularPuntos(int clienteId, double montoCompra) {
        puntosService.acumularPuntos(clienteId, montoCompra);
    }
    
    // Método adicional para obtener información completa del cliente con puntos
    public String obtenerInfoPuntosCompleta(int clienteId) {
        try {
            Cliente cliente = clienteService.buscarCliente(clienteId);
            int puntos = puntosService.consultarPuntos(clienteId);
            return String.format("%s %s - %d puntos", 
                cliente.getNombre(), cliente.getApellido(), puntos);
        } catch (Exception e) {
            return "Cliente no encontrado";
        }
    }
}