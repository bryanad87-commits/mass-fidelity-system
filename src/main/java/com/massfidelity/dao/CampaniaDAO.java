package com.massfidelity.dao;

import com.massfidelity.model.Campania;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CampaniaDAO {
    
    public void crearCampania(Campania campania) throws SQLException {
        String sql = "INSERT INTO campanias (nombre, descripcion, fecha_inicio, fecha_fin, activa, puntos_extra, fecha_creacion) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, campania.getNombre());
            stmt.setString(2, campania.getDescripcion());
            stmt.setTimestamp(3, new Timestamp(campania.getFechaInicio().getTime()));
            stmt.setTimestamp(4, new Timestamp(campania.getFechaFin().getTime()));
            stmt.setBoolean(5, campania.isActiva());
            stmt.setInt(6, campania.getPuntosExtra());
            stmt.setTimestamp(7, new Timestamp(campania.getFechaCreacion().getTime()));
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        campania.setId(generatedKeys.getInt(1));
                    }
                }
            }
        }
    }
    
    public List<Campania> listarTodas() throws SQLException {
        String sql = "SELECT * FROM campanias ORDER BY fecha_creacion DESC";
        List<Campania> campanias = new ArrayList<>();
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                campanias.add(mapearCampania(rs));
            }
        }
        
        return campanias;
    }
    
    public void actualizarEstado(int campaniaId, boolean activa) throws SQLException {
        String sql = "UPDATE campanias SET activa = ? WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setBoolean(1, activa);
            stmt.setInt(2, campaniaId);
            stmt.executeUpdate();
        }
    }
    
    public void eliminarCampania(int campaniaId) throws SQLException {
        String sql = "DELETE FROM campanias WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, campaniaId);
            stmt.executeUpdate();
        }
    }
    
    private Campania mapearCampania(ResultSet rs) throws SQLException {
        Campania campania = new Campania();
        campania.setId(rs.getInt("id"));
        campania.setNombre(rs.getString("nombre"));
        campania.setDescripcion(rs.getString("descripcion"));
        campania.setFechaInicio(rs.getTimestamp("fecha_inicio"));
        campania.setFechaFin(rs.getTimestamp("fecha_fin"));
        campania.setActiva(rs.getBoolean("activa"));
        campania.setPuntosExtra(rs.getInt("puntos_extra"));
        campania.setFechaCreacion(rs.getTimestamp("fecha_creacion"));
        return campania;
    }
}