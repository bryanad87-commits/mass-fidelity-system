package com.massfidelity.controller;

import com.massfidelity.model.Cliente;
import com.massfidelity.service.ClienteService;
import java.util.List;

public class ClienteController {
    private ClienteService clienteService;
    
    public ClienteController() {
        this.clienteService = new ClienteService();
    }
    
    public void registrarCliente(Cliente cliente) {
        clienteService.registrarCliente(cliente);
    }
    
    public List<Cliente> listarClientes() {
        return clienteService.listarClientes();
    }
    
    public Cliente buscarCliente(int id) {
        return clienteService.buscarCliente(id);
    }
    
    public void actualizarPuntosCliente(int clienteId, int puntos) {
        clienteService.actualizarPuntosCliente(clienteId, puntos);
    }
    
}