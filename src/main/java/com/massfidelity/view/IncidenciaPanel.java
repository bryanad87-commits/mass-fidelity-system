package com.massfidelity.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class IncidenciaPanel extends JPanel {
    private JTable tablaIncidencias;
    private DefaultTableModel tableModel;
    private JComboBox<String> cmbTipo, cmbPrioridad, cmbEstado;
    private JTextField txtTitulo, txtCliente;
    private JTextArea txtDescripcion;

    public IncidenciaPanel() {
        initializeComponents();
        setupLayout();
        cargarDatosEjemplo();
    }

    private void initializeComponents() {
        // Modelo de tabla para incidencias
        String[] columnNames = {"ID", "Título", "Cliente", "Tipo", "Prioridad", "Fecha", "Estado"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablaIncidencias = new JTable(tableModel);
        tablaIncidencias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Comboboxes
        cmbTipo = new JComboBox<>(new String[]{
            "Problema con puntos", "Error en canje", "Datos incorrectos", 
            "Problema técnico", "Sugerencia", "Otro"
        });

        cmbPrioridad = new JComboBox<>(new String[]{
            "Baja", "Media", "Alta", "Crítica"
        });

        cmbEstado = new JComboBox<>(new String[]{
            "Pendiente", "En Proceso", "Resuelta", "Cerrada"
        });

        // Campos de texto
        txtTitulo = new JTextField(20);
        txtCliente = new JTextField(15);
        txtDescripcion = new JTextArea(4, 20);
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
    }

    private void setupLayout() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Título
        JLabel titulo = new JLabel("⚠️ REGISTRAR INCIDENCIAS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 82, 155));
        titulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 30, 0));

        // Panel principal con dos secciones
        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 20, 0));

        // Panel izquierdo - Formulario
        JPanel formularioPanel = createFormularioPanel();

        // Panel derecho - Lista
        JPanel listaPanel = createListaPanel();

        mainPanel.add(formularioPanel);
        mainPanel.add(listaPanel);

        add(titulo, BorderLayout.NORTH);
        add(mainPanel, BorderLayout.CENTER);
    }

    private JPanel createFormularioPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Registrar Nueva Incidencia"
        ));
        panel.setBackground(Color.WHITE);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Campos del formulario
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Título:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtTitulo, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Cliente:"), gbc);
        gbc.gridx = 1;
        formPanel.add(txtCliente, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Tipo:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbTipo, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Prioridad:*"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbPrioridad, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("Descripción:"), gbc);
        gbc.gridx = 1;
        formPanel.add(new JScrollPane(txtDescripcion), gbc);

        gbc.gridx = 0; gbc.gridy = 5;
        formPanel.add(new JLabel("Estado:"), gbc);
        gbc.gridx = 1;
        formPanel.add(cmbEstado, gbc);

        // Botones
        gbc.gridx = 0; gbc.gridy = 6;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 8, 8, 8);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnRegistrar = new JButton("📝 Registrar Incidencia");
        JButton btnLimpiar = new JButton("🧹 Limpiar");

        btnRegistrar.setBackground(new Color(0, 82, 155));
        btnRegistrar.setForeground(Color.WHITE);
        btnLimpiar.setBackground(Color.LIGHT_GRAY);

        btnRegistrar.addActionListener(e -> registrarIncidencia());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        buttonPanel.add(btnRegistrar);
        buttonPanel.add(btnLimpiar);

        formPanel.add(buttonPanel, gbc);

        panel.add(formPanel, BorderLayout.CENTER);
        return panel;
    }

    private JPanel createListaPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(0, 82, 155)), 
            "Incidencias Registradas"
        ));
        panel.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tablaIncidencias);
        
        // Panel de filtros
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JComboBox<String> cmbFiltroEstado = new JComboBox<>(new String[]{
            "Todas", "Pendiente", "En Proceso", "Resuelta", "Cerrada"
        });
        JButton btnFiltrar = new JButton("Filtrar");

        filterPanel.add(new JLabel("Filtrar por estado:"));
        filterPanel.add(cmbFiltroEstado);
        filterPanel.add(btnFiltrar);

        // Panel de botones de acción
        JPanel actionPanel = new JPanel(new FlowLayout());
        JButton btnActualizar = new JButton("🔄 Actualizar Estado");
        JButton btnDetalles = new JButton("📋 Ver Detalles");

        btnActualizar.setBackground(Color.ORANGE);
        btnActualizar.setForeground(Color.WHITE);
        btnDetalles.setBackground(new Color(0, 82, 155));
        btnDetalles.setForeground(Color.WHITE);

        actionPanel.add(btnActualizar);
        actionPanel.add(btnDetalles);

        panel.add(filterPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(actionPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void cargarDatosEjemplo() {
        // Datos de ejemplo para incidencias
        Object[][] datos = {
            {1, "Puntos no asignados", "Juan Pérez", "Problema con puntos", "Alta", "15/01/2025", "🟡 En Proceso"},
            {2, "Error en canje", "María Gómez", "Error en canje", "Media", "14/01/2025", "🔴 Pendiente"},
            {3, "Datos incorrectos", "Carlos López", "Datos incorrectos", "Baja", "13/01/2025", "🟢 Resuelta"}
        };

        for (Object[] fila : datos) {
            tableModel.addRow(fila);
        }
    }

    private void registrarIncidencia() {
        String titulo = txtTitulo.getText().trim();
        String cliente = txtCliente.getText().trim();
        String tipo = (String) cmbTipo.getSelectedItem();
        String prioridad = (String) cmbPrioridad.getSelectedItem();
        String estado = (String) cmbEstado.getSelectedItem();

        if (titulo.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "El título es obligatorio",
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Agregar a la tabla
        Object[] nuevaFila = {
            tableModel.getRowCount() + 1,
            titulo,
            cliente.isEmpty() ? "No especificado" : cliente,
            tipo,
            prioridad,
            java.time.LocalDate.now().toString(),
            getEstadoIcon(estado) + " " + estado
        };
        tableModel.addRow(nuevaFila);

        JOptionPane.showMessageDialog(this,
            "✅ Incidencia registrada exitosamente\nID: " + (tableModel.getRowCount()),
            "Éxito", JOptionPane.INFORMATION_MESSAGE);

        limpiarFormulario();
    }

    private String getEstadoIcon(String estado) {
        switch (estado) {
            case "Pendiente": return "🔴";
            case "En Proceso": return "🟡";
            case "Resuelta": return "🟢";
            case "Cerrada": return "🔵";
            default: return "⚪";
        }
    }

    private void limpiarFormulario() {
        txtTitulo.setText("");
        txtCliente.setText("");
        txtDescripcion.setText("");
        cmbTipo.setSelectedIndex(0);
        cmbPrioridad.setSelectedIndex(0);
        cmbEstado.setSelectedIndex(0);
        txtTitulo.requestFocus();
    }

    public void actualizarDatos() {
    // Recargar incidencias si es necesario
    System.out.println("✅ Datos actualizados en módulo de incidencias");
}
}