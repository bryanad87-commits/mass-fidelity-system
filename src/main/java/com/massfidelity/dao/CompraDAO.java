package com.massfidelity.dao;

import com.massfidelity.model.Compra;
import com.massfidelity.model.DetalleCompra;
import com.massfidelity.model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompraDAO {
    
    public void crearCompra(Compra compra) throws SQLException {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false); // Iniciar transacción

            // 1. Insertar compra
            String sqlCompra = "INSERT INTO compras (cliente_id, fecha_compra, monto_total, puntos_obtenidos) " +
                              "VALUES (?, ?, ?, ?)";
            
            try (PreparedStatement stmt = conn.prepareStatement(sqlCompra, Statement.RETURN_GENERATED_KEYS)) {
                stmt.setInt(1, compra.getCliente().getId());
                stmt.setTimestamp(2, new Timestamp(compra.getFechaCompra().getTime()));
                stmt.setDouble(3, compra.getMontoTotal());
                stmt.setInt(4, compra.getPuntosObtenidos());
                
                int affectedRows = stmt.executeUpdate();
                
                if (affectedRows > 0) {
                    try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                        if (generatedKeys.next()) {
                            compra.setId(generatedKeys.getInt(1));
                        }
                    }
                }
            }

            // 2. Insertar detalles de compra
            String sqlDetalle = "INSERT INTO detalles_compra (compra_id, producto_id, cantidad, precio_unitario, subtotal) " +
                               "VALUES (?, ?, ?, ?, ?)";
            
            try (PreparedStatement stmt = conn.prepareStatement(sqlDetalle)) {
                for (DetalleCompra detalle : compra.getDetalles()) {
                    stmt.setInt(1, compra.getId());
                    stmt.setInt(2, detalle.getProducto().getId());
                    stmt.setInt(3, detalle.getCantidad());
                    stmt.setDouble(4, detalle.getPrecioUnitario());
                    stmt.setDouble(5, detalle.getSubtotal());
                    stmt.addBatch();
                }
                stmt.executeBatch();
            }

            conn.commit(); // Confirmar transacción
            System.out.println("✅ Compra registrada exitosamente");

        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback(); // Revertir en caso de error
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
            }
        }
    }
    
    public List<Compra> listarComprasPorCliente(int clienteId) throws SQLException {
        String sql = "SELECT c.*, cli.dni, cli.nombre, cli.apellido " +
                    "FROM compras c " +
                    "INNER JOIN clientes cli ON c.cliente_id = cli.id " +
                    "WHERE c.cliente_id = ? " +
                    "ORDER BY c.fecha_compra DESC";
        
        List<Compra> compras = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, clienteId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Compra compra = new Compra();
                compra.setId(rs.getInt("id"));
                
                // Crear cliente básico
                Cliente cliente = new Cliente();
                cliente.setId(clienteId);
                cliente.setDni(rs.getString("dni"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                compra.setCliente(cliente);
                
                compra.setFechaCompra(rs.getTimestamp("fecha_compra"));
                compra.setMontoTotal(rs.getDouble("monto_total"));
                compra.setPuntosObtenidos(rs.getInt("puntos_obtenidos"));
                
                compras.add(compra);
            }
        }
        
        return compras;
    }
}