package com.massfidelity.view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Paneles para los 7 casos de uso
    private ClientePanel clientePanel;
    private CompraPanel compraPanel;
    private PuntosPanel puntosPanel;
    private CanjePanel canjePanel;
    private CampaniaPanel campaniaPanel;
    private IncidenciaPanel incidenciaPanel;
    private LoginPanel loginPanel;
    
    public MainFrame() {
        setTitle("Sistema de Fidelización - Tiendas Mass");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        initializeComponents();
        setupLayout();
        showLoginPanel(); // Empezar con login
    }
    
    private void initializeComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Crear todos los paneles
        loginPanel = new LoginPanel(this);
        clientePanel = new ClientePanel();
        compraPanel = new CompraPanel();
        puntosPanel = new PuntosPanel();
        canjePanel = new CanjePanel();
        campaniaPanel = new CampaniaPanel();
        incidenciaPanel = new IncidenciaPanel();
        
        // Agregar paneles al CardLayout
        mainPanel.add(loginPanel, "LOGIN");
        mainPanel.add(createMainMenuPanel(), "MENU");
        mainPanel.add(clientePanel, "CLIENTES");
        mainPanel.add(compraPanel, "COMPRAS");
        mainPanel.add(puntosPanel, "PUNTOS");
        mainPanel.add(canjePanel, "CANJES");
        mainPanel.add(campaniaPanel, "CAMPAÑAS");
        mainPanel.add(incidenciaPanel, "INCIDENCIAS");
    }
    
    private void setupLayout() {
        // Barra de menú superior (solo visible después del login)
        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);
        
        add(mainPanel);
    }
    
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem menuPrincipal = new JMenuItem("Menú Principal");
        JMenuItem menuSalir = new JMenuItem("Salir");
        
        menuPrincipal.addActionListener(e -> showMainMenu());
        menuSalir.addActionListener(e -> System.exit(0));
        
        menuSistema.add(menuPrincipal);
        menuSistema.add(new JSeparator());
        menuSistema.add(menuSalir);
        
        JMenu menuModulos = new JMenu("Módulos");
        String[] modulos = {
            "Gestión de Clientes", "Registrar Compra", "Consultar Puntos",
            "Realizar Canje", "Gestión de Campañas", "Registrar Incidencias"
        };
        
        for (int i = 0; i < modulos.length; i++) {
            JMenuItem item = new JMenuItem(modulos[i]);
            final int index = i;
            item.addActionListener(e -> showModule(index));
            menuModulos.add(item);
        }
        
        menuBar.add(menuSistema);
        menuBar.add(menuModulos);
        
        return menuBar;
    }
    
    private JPanel createMainMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(245, 245, 245));
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 82, 155)); // Azul Mass
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JLabel headerLabel = new JLabel("SISTEMA DE FIDELIZACIÓN - TIENDAS MASS", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        buttonPanel.setBackground(new Color(245, 245, 245));
        
        // Crear botones para los 7 casos de uso
        JButton[] buttons = {
            createMenuButton("👥 REGISTRAR CLIENTE", "cliente"),
            createMenuButton("🛒 REGISTRAR COMPRA", "compra"),
            createMenuButton("⭐ CONSULTAR PUNTOS", "puntos"),
            createMenuButton("🎁 REALIZAR CANJE", "canje"),
            createMenuButton("📢 GESTIÓN DE CAMPAÑAS", "campania"),
            createMenuButton("⚠️ REGISTRAR INCIDENCIAS", "incidencia")
        };
        
        for (JButton button : buttons) {
            buttonPanel.add(button);
        }
        
        panel.add(headerPanel, BorderLayout.NORTH);
        panel.add(buttonPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JButton createMenuButton(String text, String action) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(Color.WHITE);
        button.setForeground(new Color(0, 82, 155));
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155), 2),
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        button.addActionListener(e -> {
            switch (action) {
                case "cliente": showClientes(); break;
                case "compra": showCompras(); break;
                case "puntos": showPuntos(); break;
                case "canje": showCanjes(); break;
                case "campania": showCampanias(); break;
                case "incidencia": showIncidencias(); break;
            }
        });
        
        return button;
    }
    
    // Métodos para mostrar los diferentes paneles
    public void showLoginPanel() {
        cardLayout.show(mainPanel, "LOGIN");
        getJMenuBar().setVisible(false);
    }
    
    public void showMainMenu() {
        cardLayout.show(mainPanel, "MENU");
        getJMenuBar().setVisible(true);
    }
    
    public void showClientes() {
        try {
            clientePanel.actualizarDatos();
            cardLayout.show(mainPanel, "CLIENTES");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de clientes: " + e.getMessage());
            cardLayout.show(mainPanel, "CLIENTES");
        }
    }
    
    public void showCompras() {
        try {
            compraPanel.actualizarDatos();
            cardLayout.show(mainPanel, "COMPRAS");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de compras: " + e.getMessage());
            cardLayout.show(mainPanel, "COMPRAS");
        }
    }
    
    public void showPuntos() {
        try {
            puntosPanel.actualizarDatos();
            cardLayout.show(mainPanel, "PUNTOS");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de puntos: " + e.getMessage());
            cardLayout.show(mainPanel, "PUNTOS");
        }
    }
    
    public void showCanjes() {
        try {
            canjePanel.actualizarDatos();
            cardLayout.show(mainPanel, "CANJES");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de canjes: " + e.getMessage());
            cardLayout.show(mainPanel, "CANJES");
        }
    }
    
    public void showCampanias() {
        try {
            campaniaPanel.actualizarDatos();
            cardLayout.show(mainPanel, "CAMPAÑAS");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de campañas: " + e.getMessage());
            cardLayout.show(mainPanel, "CAMPAÑAS");
        }
    }
    
    public void showIncidencias() {
        try {
            incidenciaPanel.actualizarDatos();
            cardLayout.show(mainPanel, "INCIDENCIAS");
        } catch (Exception e) {
            System.err.println("❌ Error al mostrar panel de incidencias: " + e.getMessage());
            cardLayout.show(mainPanel, "INCIDENCIAS");
        }
    }
    
    private void showModule(int index) {
        switch (index) {
            case 0: showClientes(); break;
            case 1: showCompras(); break;
            case 2: showPuntos(); break;
            case 3: showCanjes(); break;
            case 4: showCampanias(); break;
            case 5: showIncidencias(); break;
        }
    }
}