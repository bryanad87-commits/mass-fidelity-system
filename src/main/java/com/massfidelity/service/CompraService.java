package com.massfidelity.service;

import com.massfidelity.dao.CompraDAO;
import com.massfidelity.dao.ClienteDAO;
import com.massfidelity.dao.ProductoDAO;
import com.massfidelity.model.Compra;
import com.massfidelity.model.DetalleCompra;
import com.massfidelity.model.Cliente;
import com.massfidelity.model.Producto;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

public class CompraService {
    private CompraDAO compraDAO;
    private ClienteDAO clienteDAO;
    private ProductoDAO productoDAO;
    
    public CompraService() {
        this.compraDAO = new CompraDAO();
        this.clienteDAO = new ClienteDAO();
        this.productoDAO = new ProductoDAO();
    }
    
    public boolean registrarCompra(Compra compra) {
        try {
            // Validar que el cliente existe
            Cliente cliente = clienteDAO.buscarPorId(compra.getCliente().getId());
            if (cliente == null) {
                System.err.println("❌ Cliente no encontrado");
                return false;
            }
            
            // Validar stock de productos
            for (DetalleCompra detalle : compra.getDetalles()) {
                Producto producto = productoDAO.buscarPorId(detalle.getProducto().getId());
                if (producto == null) {
                    System.err.println("❌ Producto no encontrado: " + detalle.getProducto().getId());
                    return false;
                }
                if (producto.getStock() < detalle.getCantidad()) {
                    System.err.println("❌ Stock insuficiente para: " + producto.getNombre());
                    return false;
                }
            }
            
            // Calcular puntos (1 punto por cada S/ 10 de compra)
            double montoTotal = compra.getDetalles().stream()
                .mapToDouble(DetalleCompra::getSubtotal)
                .sum();
            int puntosObtenidos = (int) (montoTotal / 10);
            
            compra.setMontoTotal(montoTotal);
            compra.setPuntosObtenidos(puntosObtenidos);
            compra.setFechaCompra(new Date());
            
            // Registrar compra
            compraDAO.crearCompra(compra);
            
            // Actualizar stock de productos
            for (DetalleCompra detalle : compra.getDetalles()) {
                Producto producto = productoDAO.buscarPorId(detalle.getProducto().getId());
                int nuevoStock = producto.getStock() - detalle.getCantidad();
                productoDAO.actualizarStock(producto.getId(), nuevoStock);
            }
            
            // Actualizar puntos del cliente
            int nuevosPuntos = cliente.getPuntosAcumulados() + puntosObtenidos;
            clienteDAO.actualizarPuntos(cliente.getId(), nuevosPuntos);
            
            System.out.println("✅ Compra registrada exitosamente");
            return true;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al registrar compra: " + e.getMessage());
            return false;
        }
    }
    
    public List<Compra> obtenerComprasPorCliente(int clienteId) {
        try {
            return compraDAO.listarComprasPorCliente(clienteId);
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener compras: " + e.getMessage());
            return List.of();
        }
    }
    
    public List<Producto> obtenerProductosDisponibles() {
        try {
            return productoDAO.listarTodos();
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener productos: " + e.getMessage());
            return List.of();
        }
    }
    
    public Cliente buscarClientePorDni(String dni) {
        try {
            // Necesitarías agregar este método en ClienteDAO
            List<Cliente> clientes = clienteDAO.listarTodos();
            return clientes.stream()
                .filter(c -> c.getDni().equals(dni))
                .findFirst()
                .orElse(null);
        } catch (SQLException e) {
            System.err.println("❌ Error al buscar cliente: " + e.getMessage());
            return null;
        }
    }
}