package com.massfidelity.service;

import com.massfidelity.dao.ClienteDAO;
import com.massfidelity.model.Cliente;
import java.sql.SQLException;

public class PuntosService {
    private ClienteDAO clienteDAO;
    
    public PuntosService() {
        this.clienteDAO = new ClienteDAO();
    }
    
    public int consultarPuntos(int clienteId) {
        try {
            Cliente cliente = clienteDAO.buscarPorId(clienteId);
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente no encontrado con ID: " + clienteId);
            }
            return cliente.getPuntosAcumulados();
        } catch (SQLException e) {
            System.err.println("Error al consultar puntos: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
    
    public void acumularPuntos(int clienteId, double montoCompra) {
        try {
            Cliente cliente = clienteDAO.buscarPorId(clienteId);
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente no encontrado");
            }
            
            // Validar monto
            if (montoCompra <= 0) {
                throw new IllegalArgumentException("El monto debe ser mayor a 0");
            }
            
            int puntosGanados = (int) (montoCompra / 10); // 1 punto por cada S/10
            int nuevosPuntos = cliente.getPuntosAcumulados() + puntosGanados;
            
            clienteDAO.actualizarPuntos(clienteId, nuevosPuntos);
            System.out.println("Puntos acumulados: " + puntosGanados + 
                             ". Total puntos: " + nuevosPuntos);
            
        } catch (SQLException e) {
            System.err.println("Error al acumular puntos: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
}