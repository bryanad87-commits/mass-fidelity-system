package com.massfidelity.test;

import com.massfidelity.dao.DatabaseConnection;
import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        System.out.println("🧪 Probando conexión a MySQL..."); 
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            
            if (conn != null && !conn.isClosed()) {
                System.out.println("✅ ¡Conexión exitosa!");
                
                // El resto del código igual...
                // [Mantener todo el código de consultas]
                
            } else {
                System.out.println("❌ No se pudo conectar a la base de datos");
            }
            
            DatabaseConnection.closeDataSource();
            
        } catch (Exception e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}