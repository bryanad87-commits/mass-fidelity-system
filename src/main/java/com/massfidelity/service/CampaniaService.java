package com.massfidelity.service;

import com.massfidelity.dao.CampaniaDAO;
import com.massfidelity.model.Campania;
import java.sql.SQLException;
import java.util.List;

public class CampaniaService {
    private CampaniaDAO campaniaDAO;
    
    public CampaniaService() {
        this.campaniaDAO = new CampaniaDAO();
    }
    
    public boolean crearCampania(Campania campania) {
        try {
            // Validar fechas
            if (campania.getFechaInicio().after(campania.getFechaFin())) {
                System.err.println("❌ La fecha de inicio debe ser anterior a la fecha de fin");
                return false;
            }
            
            campaniaDAO.crearCampania(campania);
            System.out.println("✅ Campaña creada exitosamente: " + campania.getNombre());
            return true;
            
        } catch (SQLException e) {
            System.err.println("❌ Error al crear campaña: " + e.getMessage());
            return false;
        }
    }
    
    public List<Campania> obtenerTodasLasCampanias() {
        try {
            return campaniaDAO.listarTodas();
        } catch (SQLException e) {
            System.err.println("❌ Error al obtener campañas: " + e.getMessage());
            return List.of();
        }
    }
    
    public boolean activarCampania(int campaniaId) {
        try {
            campaniaDAO.actualizarEstado(campaniaId, true);
            System.out.println("✅ Campaña activada: " + campaniaId);
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al activar campaña: " + e.getMessage());
            return false;
        }
    }
    
    public boolean desactivarCampania(int campaniaId) {
        try {
            campaniaDAO.actualizarEstado(campaniaId, false);
            System.out.println("✅ Campaña desactivada: " + campaniaId);
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al desactivar campaña: " + e.getMessage());
            return false;
        }
    }
    
    public boolean eliminarCampania(int campaniaId) {
        try {
            campaniaDAO.eliminarCampania(campaniaId);
            System.out.println("✅ Campaña eliminada: " + campaniaId);
            return true;
        } catch (SQLException e) {
            System.err.println("❌ Error al eliminar campaña: " + e.getMessage());
            return false;
        }
    }
}