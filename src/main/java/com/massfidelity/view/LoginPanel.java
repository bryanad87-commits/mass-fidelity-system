package com.massfidelity.view;

import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    private MainFrame mainFrame;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    
    public LoginPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        initializeComponents();
        setupLayout();
    }
    
    private void initializeComponents() {
        txtUsuario = new JTextField(20);
        txtPassword = new JPasswordField(20);
        
        // Enter para login rápido
        txtPassword.addActionListener(e -> realizarLogin());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout());
        setBackground(new Color(0, 82, 155)); // Fondo azul Mass
        
        // Panel central de login
        JPanel loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        loginPanel.setPreferredSize(new Dimension(400, 500));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Logo/Title
        JLabel lblTitle = new JLabel("TIENDAS MASS", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(new Color(0, 82, 155));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        loginPanel.add(lblTitle, gbc);
        
        JLabel lblSubtitle = new JLabel("Sistema de Fidelización", JLabel.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.GRAY);
        gbc.gridy = 1;
        loginPanel.add(lblSubtitle, gbc);
        
        // Espacio
        gbc.gridy = 2;
        loginPanel.add(Box.createVerticalStrut(40), gbc);
        
        // Campos de login
        gbc.gridwidth = 1;
        gbc.gridy = 3;
        gbc.gridx = 0;
        loginPanel.add(new JLabel("Usuario:"), gbc);
        
        gbc.gridx = 1;
        loginPanel.add(txtUsuario, gbc);
        
        gbc.gridy = 4;
        gbc.gridx = 0;
        loginPanel.add(new JLabel("Contraseña:"), gbc);
        
        gbc.gridx = 1;
        loginPanel.add(txtPassword, gbc);
        
        // Botón de login
        gbc.gridy = 5;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        
        JButton btnLogin = new JButton("INICIAR SESIÓN");
        btnLogin.setBackground(new Color(0, 82, 155));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        btnLogin.setFocusPainted(false);
        btnLogin.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogin.addActionListener(e -> realizarLogin());
        
        loginPanel.add(btnLogin, gbc);
        
        // Credenciales de demo
        gbc.gridy = 6;
        JLabel lblDemo = new JLabel("Demo: admin / admin", JLabel.CENTER);
        lblDemo.setFont(new Font("Arial", Font.ITALIC, 10));
        lblDemo.setForeground(Color.GRAY);
        loginPanel.add(lblDemo, gbc);
        
        // Centrar el panel de login
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(new Color(0, 82, 155));
        centerPanel.add(loginPanel);
        
        add(centerPanel, BorderLayout.CENTER);
    }
    
    private void realizarLogin() {
        String usuario = txtUsuario.getText().trim();
        String password = new String(txtPassword.getPassword());
        
        // Login simple de demo
        if ((usuario.equals("admin") && password.equals("admin")) || 
            (usuario.equals("user") && password.equals("user"))) {
            
            JOptionPane.showMessageDialog(this, 
                "¡Bienvenido al Sistema de Fidelización!", 
                "Login Exitoso", JOptionPane.INFORMATION_MESSAGE);
            
            mainFrame.showMainMenu();
            
        } else {
            JOptionPane.showMessageDialog(this, 
                "Usuario o contraseña incorrectos\nUse: admin/admin o user/user", 
                "Error de Login", JOptionPane.ERROR_MESSAGE);
            
            txtPassword.setText("");
            txtUsuario.requestFocus();
        }
    }
}