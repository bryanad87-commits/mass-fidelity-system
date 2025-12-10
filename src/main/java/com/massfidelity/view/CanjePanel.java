package com.massfidelity.view;

import javax.swing.*;
import java.awt.*;

public class CanjePanel extends JPanel {
    private JComboBox<String> cmbClientes;
    private JComboBox<String> cmbProductos;
    private JLabel lblPuntosDisponibles, lblPuntosRequeridos, lblInfoCanje;
    private JTextField txtCantidad;

    public CanjePanel() {
        initializeComponents();
        setupLayout();
    }

    private void initializeComponents() {
        // ComboBox con datos de ejemplo
        cmbClientes = new JComboBox<>(new String[]{
            "Juan Pérez (DNI: 12345678) - 150 puntos",
            "María Gómez (DNI: 87654321) - 75 puntos", 
            "Carlos López (DNI: 45678912) - 200 puntos"
        });

        cmbProductos = new JComboBox<>(new String[]{
            "Arroz Costeño 5kg - 10 puntos",
            "Aceite Primor 1L - 5 puntos",
            "Leche Gloria 1L - 3 puntos",
            "Azúcar Rubia 1kg - 2 puntos",
            "Atún Florida 400g - 4 puntos"
        });

        lblPuntosDisponibles = new JLabel("150 puntos", JLabel.CENTER);
        lblPuntosDisponibles.setFont(new Font("Arial", Font.BOLD, 16));
        lblPuntosDisponibles.setForeground(new Color(0, 82, 155));

        lblPuntosRequeridos = new JLabel("10 puntos", JLabel.CENTER);
        lblPuntosRequeridos.setFont(new Font("Arial", Font.BOLD, 16));
        lblPuntosRequeridos.setForeground(new Color(220, 0, 0));

        lblInfoCanje = new JLabel("Puntos suficientes ✓", JLabel.CENTER);
        lblInfoCanje.setFont(new Font("Arial", Font.BOLD, 14));
        lblInfoCanje.setForeground(new Color(0, 128, 0));

        txtCantidad = new JTextField("1", 5);

        // Listeners para actualizar información
        cmbClientes.addActionListener(e -> actualizarPuntosCliente());
        cmbProductos.addActionListener(e -> actualizarPuntosProducto());
        txtCantidad.addActionListener(e -> validarCanje());
    }

    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("🎁 REALIZAR CANJE DE PUNTOS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 82, 155));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        // Panel principal
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        // Panel izquierdo - Selección
        JPanel seleccionPanel = createSeleccionPanel();

        // Panel derecho - Resumen y confirmación
        JPanel confirmacionPanel = createConfirmacionPanel();

        mainPanel.add(seleccionPanel);
        mainPanel.add(confirmacionPanel);

        add(titulo, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createSeleccionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Selección de Canje"
        ));
        panel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Selección de cliente
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbClientes, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Puntos Disponibles:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lblPuntosDisponibles, gbc);

        // Separador
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.gridwidth = 2;
        formPanel.add(new JSeparator(), gbc);

        // Selección de producto
        gbc.gridy = 3; gbc.gridwidth = 1;
        formPanel.add(new JLabel("Producto a Canjear:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbProductos, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Puntos Requeridos:"), gbc);
        gbc.gridx = 1;
        formPanel.add(lblPuntosRequeridos, gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Cantidad:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtCantidad, gbc);

        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(lblInfoCanje, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createConfirmacionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Resumen del Canje"
        ));
        panel.setBackground(Color.WHITE);

        JPanel infoPanel = new JPanel(new GridBagLayout());
        infoPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Información del resumen
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        JLabel lblResumen = new JLabel("<html><div style='text-align: center;'>"
            + "Cliente: <b>Juan Pérez</b><br>"
            + "Producto: <b>Arroz Costeño 5kg</b><br>"
            + "Cantidad: <b>1 unidad</b><br><br>"
            + "Puntos a descontar: <b style='color: red;'>10 puntos</b><br>"
            + "Puntos restantes: <b style='color: green;'>140 puntos</b>"
            + "</div></html>", JLabel.CENTER);
        infoPanel.add(lblResumen, gbc);

        gbc.gridy = 1;
        JButton btnConfirmar = new JButton("✅ Confirmar Canje");
        btnConfirmar.setBackground(new Color(34, 139, 34)); // Verde
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Arial", Font.BOLD, 16));
        btnConfirmar.addActionListener(e -> confirmarCanje());
        infoPanel.add(btnConfirmar, gbc);

        gbc.gridy = 2;
        JButton btnLimpiar = new JButton("🔄 Nuevo Canje");
        btnLimpiar.setBackground(Color.LIGHT_GRAY);
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        infoPanel.add(btnLimpiar, gbc);

        panel.add(infoPanel, BorderLayout.CENTER);
        return panel;
    }

    private void actualizarPuntosCliente() {
        // Simular actualización de puntos según cliente seleccionado
        int index = cmbClientes.getSelectedIndex();
        int[] puntos = {150, 75, 200};
        if (index >= 0 && index < puntos.length) {
            lblPuntosDisponibles.setText(puntos[index] + " puntos");
        }
        validarCanje();
    }

    private void actualizarPuntosProducto() {
        // Simular puntos requeridos según producto
        int index = cmbProductos.getSelectedIndex();
        int[] puntosRequeridos = {10, 5, 3, 2, 4};
        if (index >= 0 && index < puntosRequeridos.length) {
            lblPuntosRequeridos.setText(puntosRequeridos[index] + " puntos");
        }
        validarCanje();
    }

    private void validarCanje() {
        try {
            int puntosDisponibles = Integer.parseInt(lblPuntosDisponibles.getText().split(" ")[0]);
            int puntosRequeridos = Integer.parseInt(lblPuntosRequeridos.getText().split(" ")[0]);
            int cantidad = Integer.parseInt(txtCantidad.getText());

            int totalRequerido = puntosRequeridos * cantidad;

            if (puntosDisponibles >= totalRequerido) {
                lblInfoCanje.setText("Puntos suficientes ✓");
                lblInfoCanje.setForeground(new Color(0, 128, 0));
            } else {
                lblInfoCanje.setText("Puntos insuficientes ✗");
                lblInfoCanje.setForeground(Color.RED);
            }
        } catch (NumberFormatException e) {
            lblInfoCanje.setText("Datos inválidos");
            lblInfoCanje.setForeground(Color.RED);
        }
    }

    private void confirmarCanje() {
        try {
            int puntosDisponibles = Integer.parseInt(lblPuntosDisponibles.getText().split(" ")[0]);
            int puntosRequeridos = Integer.parseInt(lblPuntosRequeridos.getText().split(" ")[0]);
            int cantidad = Integer.parseInt(txtCantidad.getText());

            int totalRequerido = puntosRequeridos * cantidad;

            if (puntosDisponibles >= totalRequerido) {
                int resultado = JOptionPane.showConfirmDialog(this,
                    "¿Confirmar canje de " + totalRequerido + " puntos?\n\n" +
                    "Cliente: " + cmbClientes.getSelectedItem() + "\n" +
                    "Producto: " + cmbProductos.getSelectedItem() + "\n" +
                    "Cantidad: " + cantidad + " unidades",
                    "Confirmar Canje", JOptionPane.YES_NO_OPTION);

                if (resultado == JOptionPane.YES_OPTION) {
                    JOptionPane.showMessageDialog(this,
                        "✅ Canje realizado exitosamente\n" +
                        "Puntos descontados: " + totalRequerido + "\n" +
                        "Puntos restantes: " + (puntosDisponibles - totalRequerido),
                        "Canje Exitoso", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Actualizar puntos disponibles
                    lblPuntosDisponibles.setText((puntosDisponibles - totalRequerido) + " puntos");
                    validarCanje();
                }
            } else {
                JOptionPane.showMessageDialog(this,
                    "❌ Puntos insuficientes para realizar el canje",
                    "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                "❌ Datos inválidos en el formulario",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarFormulario() {
        cmbClientes.setSelectedIndex(0);
        cmbProductos.setSelectedIndex(0);
        txtCantidad.setText("1");
        actualizarPuntosCliente();
        actualizarPuntosProducto();
    }

    public void actualizarDatos() {
    // Recargar productos canjeables si es necesario
    System.out.println("✅ Datos actualizados en módulo de canjes");
}
}