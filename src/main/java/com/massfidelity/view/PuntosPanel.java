package com.massfidelity.view;
import com.massfidelity.controller.ClienteController;
import com.massfidelity.controller.PuntosController;
import com.massfidelity.model.Cliente;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PuntosPanel extends JPanel {
    private PuntosController puntosController;
    private ClienteController clienteController;
    private JComboBox<Cliente> cmbClientes;
    private JLabel lblPuntosActuales, lblInfoCliente;
    private JTextField txtMontoCompra;
    
    public PuntosPanel() {
        puntosController = new PuntosController();
        clienteController = new ClienteController();
        initializeComponents();
        setupLayout();
        actualizarDatos();
    }
    
    private void initializeComponents() {
        cmbClientes = new JComboBox<>();
        cargarClientes();
        
        lblPuntosActuales = new JLabel("0 puntos", JLabel.CENTER);
        lblPuntosActuales.setFont(new Font("Arial", Font.BOLD, 24));
        lblPuntosActuales.setForeground(new Color(0, 82, 155));
        lblPuntosActuales.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        lblInfoCliente = new JLabel("Seleccione un cliente", JLabel.CENTER);
        lblInfoCliente.setFont(new Font("Arial", Font.PLAIN, 12));
        lblInfoCliente.setForeground(Color.GRAY);
        
        txtMontoCompra = new JTextField(10);
        
        cmbClientes.addActionListener(e -> actualizarPuntosDisplay());
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título
        JLabel titulo = new JLabel("⭐ CONSULTAR Y ACUMULAR PUNTOS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 82, 155));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));
        
        // Panel principal con dos secciones
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        
        // Sección izquierda - Consulta
        JPanel consultaPanel = createConsultaPanel();
        
        // Sección derecha - Acumulación
        JPanel acumulacionPanel = createAcumulacionPanel();
        
        mainPanel.add(consultaPanel);
        mainPanel.add(acumulacionPanel);
        
        add(titulo, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }
    
    private JPanel createConsultaPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Consulta de Puntos"
        ));
        panel.setBackground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Seleccionar Cliente:"), gbc);
        
        gbc.gridx = 1;
        formPanel.add(cmbClientes, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.gridwidth = 2;
        formPanel.add(lblInfoCliente, gbc);
        
        gbc.gridy = 2;
        formPanel.add(lblPuntosActuales, gbc);
        
        gbc.gridy = 3;
        JButton btnConsultar = new JButton("🔄 Actualizar Consulta");
        btnConsultar.setBackground(new Color(0, 82, 155));
        btnConsultar.setForeground(Color.WHITE);
        btnConsultar.addActionListener(e -> actualizarPuntosDisplay());
        formPanel.add(btnConsultar, gbc);
        
        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createAcumulacionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Acumular Puntos por Compra"
        ));
        panel.setBackground(Color.WHITE);
        
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Cliente Seleccionado:"), gbc);
        
        gbc.gridx = 1;
        JLabel lblClienteActual = new JLabel("Ninguno");
        lblClienteActual.setFont(new Font("Arial", Font.BOLD, 12));
        formPanel.add(lblClienteActual, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Monto de Compra (S/):"), gbc);
        
        gbc.gridx = 1;
        formPanel.add(txtMontoCompra, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        JLabel lblInfoPuntos = new JLabel("1 punto por cada S/10 de compra", JLabel.CENTER);
        lblInfoPuntos.setFont(new Font("Arial", Font.ITALIC, 11));
        lblInfoPuntos.setForeground(Color.GRAY);
        formPanel.add(lblInfoPuntos, gbc);
        
        gbc.gridy = 3;
        JButton btnAcumular = new JButton("💰 Acumular Puntos");
        btnAcumular.setBackground(new Color(34, 139, 34)); // Verde
        btnAcumular.setForeground(Color.WHITE);
        btnAcumular.setFont(new Font("Arial", Font.BOLD, 14));
        btnAcumular.addActionListener(e -> acumularPuntos());
        formPanel.add(btnAcumular, gbc);
        
        // Actualizar label cuando cambia el cliente
        cmbClientes.addActionListener(e -> {
            Cliente cliente = (Cliente) cmbClientes.getSelectedItem();
            lblClienteActual.setText(cliente != null ? 
                cliente.getNombre() + " " + cliente.getApellido() : "Ninguno");
        });
        
        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }
    
    private void cargarClientes() {
        try {
            List<Cliente> clientes = clienteController.listarClientes();
            cmbClientes.removeAllItems();
            for (Cliente cliente : clientes) {
                cmbClientes.addItem(cliente);
            }
            
            if (clientes.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "No hay clientes registrados. Por favor registre clientes primero.",
                    "Información", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar clientes: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void actualizarPuntosDisplay() {
        try {
            Cliente clienteSeleccionado = (Cliente) cmbClientes.getSelectedItem();
            if (clienteSeleccionado != null) {
                int puntos = puntosController.consultarPuntos(clienteSeleccionado.getId());
                lblPuntosActuales.setText(puntos + " puntos");
                
                // Cambiar color según la cantidad de puntos
                if (puntos >= 100) {
                    lblPuntosActuales.setForeground(new Color(0, 128, 0)); // Verde
                } else if (puntos >= 50) {
                    lblPuntosActuales.setForeground(new Color(255, 165, 0)); // Naranja
                } else {
                    lblPuntosActuales.setForeground(Color.RED);
                }
            } else {
                lblPuntosActuales.setText("Seleccione un cliente");
                lblPuntosActuales.setForeground(Color.BLACK);
            }
        } catch (Exception ex) {
            lblPuntosActuales.setText("Error al consultar");
            lblPuntosActuales.setForeground(Color.RED);
            JOptionPane.showMessageDialog(this, 
                "Error al consultar puntos: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void acumularPuntos() {
        try {
            Cliente clienteSeleccionado = (Cliente) cmbClientes.getSelectedItem();
            if (clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(this, 
                    "Seleccione un cliente primero",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (txtMontoCompra.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Ingrese el monto de la compra",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            double monto = Double.parseDouble(txtMontoCompra.getText().trim());
            if (monto <= 0) {
                JOptionPane.showMessageDialog(this, 
                    "El monto debe ser mayor a 0",
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Confirmar la operación
            int confirm = JOptionPane.showConfirmDialog(this,
                "¿Registrar compra de S/" + monto + " para " + 
                clienteSeleccionado.getNombre() + " " + clienteSeleccionado.getApellido() + "?",
                "Confirmar Acumulación", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                puntosController.acumularPuntos(clienteSeleccionado.getId(), monto);
                
                JOptionPane.showMessageDialog(this, 
                    "¡Puntos acumulados exitosamente!\n" +
                    "Cliente: " + clienteSeleccionado.getNombre() + " " + clienteSeleccionado.getApellido() + "\n" +
                    "Monto: S/" + monto + "\n" +
                    "Puntos ganados: " + (int)(monto / 10),
                    "Éxito", JOptionPane.INFORMATION_MESSAGE);
                
                txtMontoCompra.setText("");
                actualizarPuntosDisplay(); // Actualizar display
                cargarClientes(); // Recargar clientes para actualizar puntos en combo
            }
            
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Ingrese un monto válido (ej: 150.50)",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void actualizarDatos() {
        cargarClientes();
        if (cmbClientes.getItemCount() > 0) {
            actualizarPuntosDisplay();
        }
    }
}