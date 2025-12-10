package com.massfidelity.test;

public class DriverTest {
    public static void main(String[] args) {
        System.out.println("🧪 Probando carga del driver MySQL...");
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("✅ ¡Driver MySQL cargado correctamente!");
            System.out.println("💡 El connector JAR funciona bien");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ ERROR: No se pudo cargar el driver MySQL");
            System.err.println("💡 Problema con el JAR en el classpath");
            e.printStackTrace();
        }
    }
}