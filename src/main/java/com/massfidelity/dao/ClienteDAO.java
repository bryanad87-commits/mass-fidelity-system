package com.massfidelity.dao;

import com.massfidelity.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    
    public void crearCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (dni, nombre, apellido, email, telefono, fecha_registro, puntos_acumulados) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, cliente.getDni());
            stmt.setString(2, cliente.getNombre());
            stmt.setString(3, cliente.getApellido());
            stmt.setString(4, cliente.getEmail());
            stmt.setString(5, cliente.getTelefono());
            stmt.setDate(6, new java.sql.Date(cliente.getFechaRegistro().getTime()));
            stmt.setInt(7, cliente.getPuntosAcumulados());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        cliente.setId(generatedKeys.getInt(1));
                    }
                }
            }
        }
    }
    
    public Cliente buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE id = ?";
        Cliente cliente = null;
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                cliente = mapearCliente(rs);
            }
        }
        
        return cliente;
    }

    public Cliente buscarPorDni(String dni) throws SQLException {
    String sql = "SELECT * FROM clientes WHERE dni = ?";
    Cliente cliente = null;
    
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        
        stmt.setString(1, dni);
        ResultSet rs = stmt.executeQuery();
        
        if (rs.next()) {
            cliente = mapearCliente(rs);
        }
    }
    
    return cliente;
}
    
    public List<Cliente> listarTodos() throws SQLException {
        String sql = "SELECT * FROM clientes";
        List<Cliente> clientes = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                clientes.add(mapearCliente(rs));
            }
        }
        
        return clientes;
    }
    
    public void actualizarPuntos(int clienteId, int nuevosPuntos) throws SQLException {
        String sql = "UPDATE clientes SET puntos_acumulados = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, nuevosPuntos);
            stmt.setInt(2, clienteId);
            stmt.executeUpdate();
        }
    }
    
    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        Cliente cliente = new Cliente();
        cliente.setId(rs.getInt("id"));
        cliente.setDni(rs.getString("dni"));
        cliente.setNombre(rs.getString("nombre"));
        cliente.setApellido(rs.getString("apellido"));
        cliente.setEmail(rs.getString("email"));
        cliente.setTelefono(rs.getString("telefono"));
        cliente.setFechaRegistro(rs.getDate("fecha_registro"));
        cliente.setPuntosAcumulados(rs.getInt("puntos_acumulados"));
        return cliente;
    }
}