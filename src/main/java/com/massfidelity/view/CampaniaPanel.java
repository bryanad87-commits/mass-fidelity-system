package com.massfidelity.view;

import com.massfidelity.controller.CampaniaController;
import com.massfidelity.model.Campania;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class CampaniaPanel extends JPanel {
    private CampaniaController campaniaController;
    private JTextField txtNombre;
    private JTextArea txtDescripcion;
    private JSpinner spnPuntosExtra;
    private JSpinner spnFechaInicio;
    private JSpinner spnFechaFin;
    private JTable tblCampanias;
    private DefaultTableModel modeloTabla;
    private List<Campania> campanias;
    
    public CampaniaPanel() {
        this.campaniaController = new CampaniaController();
        initComponents();
        cargarCampanias();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // Panel superior - Formulario para nueva campaña
        JPanel panelFormulario = crearPanelFormulario();
        
        // Panel central - Lista de campañas
        JPanel panelLista = crearPanelLista();
        
        // Panel inferior - Botones de acción
        JPanel panelAcciones = crearPanelAcciones();
        
        add(panelFormulario, BorderLayout.NORTH);
        add(panelLista, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);
    }
    
    private JPanel crearPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Nueva Campaña"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Nombre
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Nombre:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 0;
        gbc.weightx = 1.0;
        txtNombre = new JTextField(20);
        panel.add(txtNombre, gbc);
        
        // Descripción
        gbc.gridx = 0; gbc.gridy = 1;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Descripción:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 1;
        gbc.weightx = 1.0;
        txtDescripcion = new JTextArea(3, 20);
        JScrollPane scrollDescripcion = new JScrollPane(txtDescripcion);
        panel.add(scrollDescripcion, gbc);
        
        // Puntos Extra
        gbc.gridx = 0; gbc.gridy = 2;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Puntos Extra:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 2;
        gbc.weightx = 1.0;
        spnPuntosExtra = new JSpinner(new SpinnerNumberModel(0, 0, 1000, 10));
        panel.add(spnPuntosExtra, gbc);
        
        // Fecha Inicio
        gbc.gridx = 0; gbc.gridy = 3;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Fecha Inicio:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 3;
        gbc.weightx = 1.0;
        spnFechaInicio = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor fechaInicioEditor = new JSpinner.DateEditor(spnFechaInicio, "dd/MM/yyyy HH:mm");
        spnFechaInicio.setEditor(fechaInicioEditor);
        panel.add(spnFechaInicio, gbc);
        
        // Fecha Fin
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.weightx = 0.0;
        panel.add(new JLabel("Fecha Fin:"), gbc);
        
        gbc.gridx = 1; gbc.gridy = 4;
        gbc.weightx = 1.0;
        spnFechaFin = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor fechaFinEditor = new JSpinner.DateEditor(spnFechaFin, "dd/MM/yyyy HH:mm");
        spnFechaFin.setEditor(fechaFinEditor);
        panel.add(spnFechaFin, gbc);
        
        // Botón Programar
        gbc.gridx = 1; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.EAST;
        JButton btnProgramar = new JButton("📅 Programar Campaña");
        btnProgramar.setBackground(new Color(0, 123, 255));
        btnProgramar.setForeground(Color.WHITE);
        btnProgramar.addActionListener(this::programarCampania);
        panel.add(btnProgramar, gbc);
        
        return panel;
    }
    
    private JPanel crearPanelLista() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Campañas Existentes"));
        
        // Modelo de tabla
        String[] columnas = {"ID", "Nombre", "Descripción", "Fecha Inicio", "Fecha Fin", "Puntos Extra", "Estado", "Vigente"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabla no editable
            }
        };
        
        tblCampanias = new JTable(modeloTabla);
        tblCampanias.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblCampanias.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                actualizarBotonesAccion();
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(tblCampanias);
        scrollPane.setPreferredSize(new Dimension(800, 200));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel crearPanelAcciones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Acciones"));
        
        JButton btnActivar = new JButton("✅ Activar");
        JButton btnDesactivar = new JButton("⏸️ Desactivar");
        JButton btnEliminar = new JButton("🗑️ Eliminar");
        JButton btnActualizar = new JButton("🔄 Actualizar Lista");
        
        // Estilos de botones
        btnActivar.setBackground(new Color(40, 167, 69));
        btnActivar.setForeground(Color.WHITE);
        
        btnDesactivar.setBackground(new Color(255, 193, 7));
        btnDesactivar.setForeground(Color.BLACK);
        
        btnEliminar.setBackground(new Color(220, 53, 69));
        btnEliminar.setForeground(Color.WHITE);
        
        btnActualizar.setBackground(new Color(108, 117, 125));
        btnActualizar.setForeground(Color.WHITE);
        
        // Acciones
        btnActivar.addActionListener(e -> activarCampania());
        btnDesactivar.addActionListener(e -> desactivarCampania());
        btnEliminar.addActionListener(e -> eliminarCampania());
        btnActualizar.addActionListener(e -> cargarCampanias());
        
        panel.add(btnActivar);
        panel.add(btnDesactivar);
        panel.add(btnEliminar);
        panel.add(btnActualizar);
        
        return panel;
    }
    
    private void programarCampania(ActionEvent e) {
        // Validar campos
        String nombre = txtNombre.getText().trim();
        String descripcion = txtDescripcion.getText().trim();
        
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la campaña", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if (descripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese la descripción de la campaña", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Date fechaInicio = (Date) spnFechaInicio.getValue();
        Date fechaFin = (Date) spnFechaFin.getValue();
        
        if (fechaInicio.after(fechaFin)) {
            JOptionPane.showMessageDialog(this, "La fecha de inicio debe ser anterior a la fecha de fin", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int puntosExtra = (int) spnPuntosExtra.getValue();
        
        // Crear campaña
        Campania campania = new Campania(nombre, descripcion, fechaInicio, fechaFin, puntosExtra);
        
        if (campaniaController.crearCampania(campania)) {
            JOptionPane.showMessageDialog(this, "✅ Campaña programada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarCampanias();
        } else {
            JOptionPane.showMessageDialog(this, "❌ Error al programar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void activarCampania() {
        int selectedRow = tblCampanias.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una campaña para activar", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int campaniaId = (int) modeloTabla.getValueAt(selectedRow, 0);
        String nombre = (String) modeloTabla.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de activar la campaña: " + nombre + "?",
            "Confirmar Activación",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (campaniaController.activarCampania(campaniaId)) {
                JOptionPane.showMessageDialog(this, "✅ Campaña activada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarCampanias();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al activar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void desactivarCampania() {
        int selectedRow = tblCampanias.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una campaña para desactivar", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int campaniaId = (int) modeloTabla.getValueAt(selectedRow, 0);
        String nombre = (String) modeloTabla.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de desactivar la campaña: " + nombre + "?",
            "Confirmar Desactivación",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (campaniaController.desactivarCampania(campaniaId)) {
                JOptionPane.showMessageDialog(this, "✅ Campaña desactivada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarCampanias();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al desactivar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void eliminarCampania() {
        int selectedRow = tblCampanias.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una campaña para eliminar", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int campaniaId = (int) modeloTabla.getValueAt(selectedRow, 0);
        String nombre = (String) modeloTabla.getValueAt(selectedRow, 1);
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de ELIMINAR permanentemente la campaña: " + nombre + "?\nEsta acción no se puede deshacer.",
            "Confirmar Eliminación",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);
        
        if (confirm == JOptionPane.YES_OPTION) {
            if (campaniaController.eliminarCampania(campaniaId)) {
                JOptionPane.showMessageDialog(this, "✅ Campaña eliminada exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                cargarCampanias();
            } else {
                JOptionPane.showMessageDialog(this, "❌ Error al eliminar la campaña", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void cargarCampanias() {
        campanias = campaniaController.obtenerTodasLasCampanias();
        modeloTabla.setRowCount(0);
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        
        for (Campania campania : campanias) {
            String estado = campania.isActiva() ? "ACTIVA" : "INACTIVA";
            String vigente = campania.isVigente() ? "SÍ" : "NO";
            
            modeloTabla.addRow(new Object[]{
                campania.getId(),
                campania.getNombre(),
                campania.getDescripcion(),
                sdf.format(campania.getFechaInicio()),
                sdf.format(campania.getFechaFin()),
                campania.getPuntosExtra() + " pts",
                estado,
                vigente
            });
        }
        
        actualizarBotonesAccion();
    }
    
    private void actualizarBotonesAccion() {
        // Esta función puede usarse para habilitar/deshabilitar botones según el estado
        // Por ahora la dejamos básica
    }
    
    private void limpiarFormulario() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        spnPuntosExtra.setValue(0);
        spnFechaInicio.setValue(new Date());
        spnFechaFin.setValue(new Date(System.currentTimeMillis() + 7 * 24 * 60 * 60 * 1000)); // +7 días
    }
    
    public void actualizarDatos() {
        cargarCampanias();
        System.out.println("✅ Datos actualizados en módulo de campañas");
    }
}