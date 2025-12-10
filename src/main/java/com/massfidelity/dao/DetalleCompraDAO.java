package com.massfidelity.dao;

import com.massfidelity.model.DetalleCompra;
import com.massfidelity.model.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleCompraDAO {
    
    public List<DetalleCompra> buscarPorCompra(int compraId) throws SQLException {
        String sql = "SELECT dc.*, p.nombre as producto_nombre, p.descripcion " +
                    "FROM detalles_compra dc " +
                    "INNER JOIN productos p ON dc.producto_id = p.id " +
                    "WHERE dc.compra_id = ?";
        
        List<DetalleCompra> detalles = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, compraId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                DetalleCompra detalle = new DetalleCompra();
                detalle.setId(rs.getInt("id"));
                
                // Crear producto
                Producto producto = new Producto();
                producto.setId(rs.getInt("producto_id"));
                producto.setNombre(rs.getString("producto_nombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecio(rs.getDouble("precio_unitario"));
                detalle.setProducto(producto);
                
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioUnitario(rs.getDouble("precio_unitario"));
                detalle.setSubtotal(rs.getDouble("subtotal"));
                
                detalles.add(detalle);
            }
        }
        
        return detalles;
    }
}