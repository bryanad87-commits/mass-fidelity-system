package com.massfidelity.service;

import com.massfidelity.dao.ClienteDAO;
import com.massfidelity.model.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ClienteService {
    private ClienteDAO clienteDAO;
    
    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }
    
    public void registrarCliente(Cliente cliente) {
        try {
            // Validaciones de negocio
            if (cliente.getDni() == null || cliente.getDni().trim().isEmpty()) {
                throw new IllegalArgumentException("El DNI es obligatorio");
            }
            if (cliente.getNombre() == null || cliente.getNombre().trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre es obligatorio");
            }
            
            clienteDAO.crearCliente(cliente);
            System.out.println("Cliente registrado exitosamente: " + cliente.getNombre());
            
        } catch (SQLException e) {
            System.err.println("Error al registrar cliente: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
    
    public List<Cliente> listarClientes() {
        try {
            return clienteDAO.listarTodos();
        } catch (SQLException e) {
            System.err.println("Error al listar clientes: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
    
    public Cliente buscarCliente(int id) {
        try {
            Cliente cliente = clienteDAO.buscarPorId(id);
            if (cliente == null) {
                throw new IllegalArgumentException("Cliente no encontrado con ID: " + id);
            }
            return cliente;
        } catch (SQLException e) {
            System.err.println("Error al buscar cliente: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
    
    public void actualizarPuntosCliente(int clienteId, int puntos) {
        try {
            if (puntos < 0) {
                throw new IllegalArgumentException("Los puntos no pueden ser negativos");
            }
            clienteDAO.actualizarPuntos(clienteId, puntos);
            System.out.println("Puntos actualizados para cliente ID: " + clienteId);
        } catch (SQLException e) {
            System.err.println("Error al actualizar puntos: " + e.getMessage());
            throw new RuntimeException("Error en el servicio", e);
        }
    }
}