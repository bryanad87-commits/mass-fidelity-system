package com.massfidelity.view;

import com.massfidelity.controller.ClienteController;
import com.massfidelity.model.Cliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientePanel extends JPanel {
    private ClienteController clienteController;
    private JTable tablaClientes;
    private DefaultTableModel tableModel;
    private JTextField txtDni, txtNombre, txtApellido, txtEmail, txtTelefono;
    
    public ClientePanel() {
        clienteController = new ClienteController();
        initializeComponents();
        setupLayout();
        actualizarDatos();
    }
    
    private void initializeComponents() {
        // Modelo de tabla
        String[] columnNames = {"ID", "DNI", "Nombre", "Apellido", "Email", "Teléfono", "Puntos"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaClientes = new JTable(tableModel);
        tablaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaClientes.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tablaClientes.setRowHeight(25);
        
        // Campos de texto
        txtDni = new JTextField(15);
        txtNombre = new JTextField(15);
        txtApellido = new JTextField(15);
        txtEmail = new JTextField(15);
        txtTelefono = new JTextField(15);
    }
    
    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Título
        JLabel titulo = new JLabel("👥 GESTIÓN DE CLIENTES", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(0, 82, 155));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Panel izquierdo - Formulario
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Registrar Nuevo Cliente"
        ));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        
        // Formulario
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("DNI:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtDni, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Nombre:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtNombre, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Apellido:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtApellido, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtEmail, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtTelefono, gbc);
        
        // Botones
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 5, 5, 5);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnRegistrar = new JButton("📝 Registrar Cliente");
        JButton btnLimpiar = new JButton("🧹 Limpiar Campos");
        
        btnRegistrar.setBackground(new Color(0, 82, 155));
        btnRegistrar.setForeground(Color.WHITE);
        btnLimpiar.setBackground(Color.LIGHT_GRAY);
        
        btnRegistrar.addActionListener(e -> registrarCliente());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        
        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnLimpiar);
        
        formPanel.add(buttonPanel, gbc);
        
        // Panel derecho - Tabla
        JScrollPane scrollPane = new JScrollPane(tablaClientes);
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Clientes Registrados"
        ));
        
        // Panel de búsqueda
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("🔍 Buscar");
        
        searchPanel.add(new JLabel("Buscar cliente:"));
        searchPanel.add(txtBuscar);
        searchPanel.add(btnBuscar);
        
        // Layout principal
        JPanel contentPanel = new JPanel(new BorderLayout(10, 10));
        contentPanel.add(titulo, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);
        
        contentPanel.add(centerPanel, BorderLayout.CENTER);
        contentPanel.add(searchPanel, BorderLayout.SOUTH);
        
        add(contentPanel, BorderLayout.CENTER);
    }
    
    private void registrarCliente() {
        try {
            String dni = txtDni.getText().trim();
            String nombre = txtNombre.getText().trim();
            String apellido = txtApellido.getText().trim();
            String email = txtEmail.getText().trim();
            String telefono = txtTelefono.getText().trim();
            
            if (dni.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Los campos marcados con (*) son obligatorios", 
                    "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Cliente cliente = new Cliente(dni, nombre, apellido, email, telefono);
            clienteController.registrarCliente(cliente);
            
            JOptionPane.showMessageDialog(this, 
                "✅ Cliente registrado exitosamente\nID: " + cliente.getId(), 
                "Éxito", JOptionPane.INFORMATION_MESSAGE);
            
            limpiarCampos();
            actualizarDatos();
            
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "❌ Error: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void limpiarCampos() {
        txtDni.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEmail.setText("");
        txtTelefono.setText("");
        txtDni.requestFocus();
    }
    
    public void actualizarDatos() {
        try {
            tableModel.setRowCount(0); // Limpiar tabla
            
            List<Cliente> clientes = clienteController.listarClientes();
            for (Cliente cliente : clientes) {
                Object[] row = {
                    cliente.getId(),
                    cliente.getDni(),
                    cliente.getNombre(),
                    cliente.getApellido(),
                    cliente.getEmail() != null ? cliente.getEmail() : "",
                    cliente.getTelefono() != null ? cliente.getTelefono() : "",
                    cliente.getPuntosAcumulados()
                };
                tableModel.addRow(row);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error al cargar clientes: " + ex.getMessage(), 
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}