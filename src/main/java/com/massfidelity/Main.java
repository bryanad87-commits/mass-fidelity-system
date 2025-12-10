package com.massfidelity;

import com.massfidelity.dao.DatabaseConnection;
import com.massfidelity.view.MainFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Inicializar el connection pool al inicio
        DatabaseConnection.initializeDataSource();
        
        // Ejecutar en el Event Dispatch Thread de Swing
        SwingUtilities.invokeLater(() -> {
            try {
                // Usar el look and feel del sistema
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            } catch (Exception e) {
                e.printStackTrace();
            }
            
            // Crear y mostrar la ventana principal
            MainFrame mainFrame = new MainFrame();
            mainFrame.setVisible(true);
            
            System.out.println("✅ Sistema de Fidelización iniciado correctamente");

            // Al finalizar la aplicación
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            DatabaseConnection.closeDataSource();
        }));
        });
    }
}