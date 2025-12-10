package com.massfidelity.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DatabaseConnection {
    private static HikariDataSource dataSource = null;
    private static String password = null;
    
    public static void initializeDataSource() {
        if (dataSource == null) {
            try {
                // Si no tenemos contraseña, pedirla
                if (password == null) {
                    password = getPasswordFromUser();
                }
                
                // Configuración del Connection Pool
                HikariConfig config = new HikariConfig();
                config.setDriverClassName("com.mysql.cj.jdbc.Driver");
                
                String url = "jdbc:mysql://localhost:3306/mass_fidelity_db?useSSL=false&serverTimezone=UTC";
                config.setJdbcUrl(url);
                config.setUsername("root");
                config.setPassword(password);
                
                // Configuración optimizada del pool
                config.setMaximumPoolSize(10);
                config.setMinimumIdle(2);
                config.setConnectionTimeout(30000); // 30 segundos
                config.setIdleTimeout(300000); // 5 minutos
                config.setMaxLifetime(1800000); // 30 minutos
                config.setLeakDetectionThreshold(15000); // Detectar leaks rápido
                
                // Configuraciones específicas de MySQL
                config.addDataSourceProperty("cachePrepStmts", "true");
                config.addDataSourceProperty("prepStmtCacheSize", "250");
                config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048");
                config.addDataSourceProperty("useServerPrepStmts", "true");
                config.addDataSourceProperty("useLocalSessionState", "true");
                config.addDataSourceProperty("rewriteBatchedStatements", "true");
                config.addDataSourceProperty("cacheResultSetMetadata", "true");
                config.addDataSourceProperty("cacheServerConfiguration", "true");
                config.addDataSourceProperty("elideSetAutoCommits", "true");
                config.addDataSourceProperty("maintainTimeStats", "false");
                
                dataSource = new HikariDataSource(config);
                
                System.out.println("✅ Connection Pool configurado exitosamente");
                System.out.println("🔗 Conectando a: " + url);
                System.out.println("👤 Usuario: root");
                
                // Verificar conexión y base de datos
                verifyDatabase();
                
            } catch (Exception e) {
                System.err.println("❌ Error configurando Connection Pool: " + e.getMessage());
                
                // Si es error de contraseña, resetear y pedir de nuevo
                if (e.getMessage().contains("Access denied")) {
                    System.err.println("💡 Error de contraseña. Intenta de nuevo.");
                    password = null;
                    dataSource = null;
                    initializeDataSource(); // Intentar de nuevo
                }
            }
        }
    }
    
    public static Connection getConnection() throws SQLException {
        if (dataSource == null) {
            initializeDataSource();
        }
        return dataSource.getConnection();
    }
    
    private static String getPasswordFromUser() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("🔐 Ingresa la contraseña de MySQL (root): ");
            return scanner.nextLine();
        }
    }
    
    private static void verifyDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as total FROM clientes")) {
            
            if (rs.next()) {
                System.out.println("📊 Base de datos lista con " + rs.getInt("total") + " clientes");
            }
        } catch (SQLException e) {
            System.err.println("⚠️ Error verificando datos: " + e.getMessage());
        }
    }
    
    public static void closeDataSource() {
        if (dataSource != null && !dataSource.isClosed()) {
            dataSource.close();
            System.out.println("🔌 Connection Pool cerrado.");
        }
    }
    
    // Método para verificar si el pool está inicializado
    public static boolean isInitialized() {
        return dataSource != null && !dataSource.isClosed();
    }
}