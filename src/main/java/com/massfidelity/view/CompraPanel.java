package com.massfidelity.view;

import com.massfidelity.controller.CompraController;
import com.massfidelity.model.Compra;
import com.massfidelity.model.DetalleCompra;
import com.massfidelity.model.Cliente;
import com.massfidelity.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

public class CompraPanel extends JPanel {
    private CompraController compraController;
    private JTextField txtDniCliente;
    private JTextField txtNombreCliente;
    private JTextField txtPuntosCliente;
    private JComboBox<Producto> cmbProductos;
    private JSpinner spnCantidad;
    private JTable tblDetalles;
    private DefaultTableModel modeloTabla;
    private JLabel lblTotal;
    private JLabel lblPuntosGanados;
    
    private Cliente clienteActual;
    private List<DetalleCompra> detalles;
    private List<Producto> productos;

    public CompraPanel() {
        this.compraController = new CompraController();
        this.detalles = new ArrayList<>();
        this.productos = compraController.obtenerProductosDisponibles();
        
        initComponents();
        cargarProductos();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Panel superior - Información del cliente
        JPanel panelCliente = crearPanelCliente();
        
        // Panel central - Agregar productos
        JPanel panelProductos = crearPanelProductos();
        
        // Panel de detalles de compra
        JPanel panelDetalles = crearPanelDetalles();
        
        // Panel inferior - Total y botones
        JPanel panelTotal = crearPanelTotal();

        // Agrupar en contenedores
        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.add(panelCliente, BorderLayout.NORTH);
        panelNorte.add(panelProductos, BorderLayout.SOUTH);
        
        JPanel panelCentro = new JPanel(new BorderLayout());
        panelCentro.add(panelDetalles, BorderLayout.CENTER);
        panelCentro.add(panelTotal, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
    }

    private JPanel crearPanelCliente() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Información del Cliente"));
        
        JLabel lblDni = new JLabel("DNI del Cliente:");
        txtDniCliente = new JTextField();
        JButton btnBuscarCliente = new JButton("Buscar");
        
        JLabel lblNombre = new JLabel("Nombre:");
        txtNombreCliente = new JTextField();
        txtNombreCliente.setEditable(false);
        
        JLabel lblPuntos = new JLabel("Puntos Acumulados:");
        txtPuntosCliente = new JTextField();
        txtPuntosCliente.setEditable(false);
        
        panel.add(lblDni);
        panel.add(txtDniCliente);
        panel.add(btnBuscarCliente);
        panel.add(new JLabel()); // Espacio vacío
        
        panel.add(lblNombre);
        panel.add(txtNombreCliente);
        panel.add(lblPuntos);
        panel.add(txtPuntosCliente);
        
        btnBuscarCliente.addActionListener(this::buscarCliente);
        txtDniCliente.addActionListener(this::buscarCliente); // Buscar al presionar Enter
        
        return panel;
    }

    private JPanel crearPanelProductos() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Agregar Productos"));
        
        JLabel lblProducto = new JLabel("Producto:");
        cmbProductos = new JComboBox<>();
        cmbProductos.setPreferredSize(new Dimension(200, 25));
        
        JLabel lblCantidad = new JLabel("Cantidad:");
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        
        JButton btnAgregar = new JButton("Agregar Producto");
        JButton btnLimpiar = new JButton("Limpiar Lista");
        
        panel.add(lblProducto);
        panel.add(cmbProductos);
        panel.add(lblCantidad);
        panel.add(spnCantidad);
        panel.add(btnAgregar);
        panel.add(btnLimpiar);
        
        btnAgregar.addActionListener(this::agregarProducto);
        btnLimpiar.addActionListener(e -> limpiarDetalles());
        
        return panel;
    }

    private JPanel crearPanelDetalles() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Detalles de la Compra"));
        
        // Modelo de tabla
        String[] columnas = {"Producto", "Precio Unit.", "Cantidad", "Subtotal", "Acción"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 4; // Solo la columna de acción es editable
            }
        };
        
        tblDetalles = new JTable(modeloTabla);
        tblDetalles.getColumnModel().getColumn(4).setCellRenderer(new ButtonRenderer());
        tblDetalles.getColumnModel().getColumn(4).setCellEditor(new ButtonEditor(new JCheckBox()));
        
        JScrollPane scrollPane = new JScrollPane(tblDetalles);
        scrollPane.setPreferredSize(new Dimension(600, 200));
        
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelTotal() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        JLabel lblTotalTexto = new JLabel("TOTAL DE LA COMPRA:");
        lblTotalTexto.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotal = new JLabel("S/ 0.00");
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(Color.BLUE);
        
        JLabel lblPuntosTexto = new JLabel("PUNTOS A GANAR:");
        lblPuntosTexto.setFont(new Font("Arial", Font.BOLD, 12));
        lblPuntosGanados = new JLabel("0 puntos");
        lblPuntosGanados.setFont(new Font("Arial", Font.BOLD, 12));
        lblPuntosGanados.setForeground(Color.GREEN.darker());
        
        JButton btnRegistrar = new JButton("REGISTRAR COMPRA");
        btnRegistrar.setBackground(new Color(34, 139, 34));
        btnRegistrar.setForeground(Color.WHITE);
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton btnCancelar = new JButton("CANCELAR");
        btnCancelar.setBackground(Color.RED);
        btnCancelar.setForeground(Color.WHITE);
        
        panel.add(lblTotalTexto);
        panel.add(lblTotal);
        panel.add(lblPuntosTexto);
        panel.add(lblPuntosGanados);
        
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panelBotones.add(btnCancelar);
        panelBotones.add(btnRegistrar);
        
        btnRegistrar.addActionListener(this::registrarCompra);
        btnCancelar.addActionListener(e -> limpiarFormulario());
        
        JPanel panelContenedor = new JPanel(new BorderLayout());
        panelContenedor.add(panel, BorderLayout.CENTER);
        panelContenedor.add(panelBotones, BorderLayout.SOUTH);
        
        return panelContenedor;
    }

    private void cargarProductos() {
        cmbProductos.removeAllItems();
        for (Producto producto : productos) {
            if (producto.getStock() > 0) {
                cmbProductos.addItem(producto);
            }
        }
    }

    private void buscarCliente(ActionEvent e) {
        String dni = txtDniCliente.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el DNI del cliente", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        clienteActual = compraController.buscarClientePorDni(dni);
        if (clienteActual != null) {
            txtNombreCliente.setText(clienteActual.getNombre() + " " + clienteActual.getApellido());
            txtPuntosCliente.setText(String.valueOf(clienteActual.getPuntosAcumulados()));
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado", "Error", JOptionPane.ERROR_MESSAGE);
            limpiarDatosCliente();
        }
    }

    private void agregarProducto(ActionEvent e) {
        if (clienteActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un cliente", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Producto producto = (Producto) cmbProductos.getSelectedItem();
        if (producto == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int cantidad = (int) spnCantidad.getValue();
        if (cantidad > producto.getStock()) {
            JOptionPane.showMessageDialog(this, 
                "Stock insuficiente. Stock disponible: " + producto.getStock(), 
                "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Crear detalle
        DetalleCompra detalle = new DetalleCompra();
        detalle.setProducto(producto);
        detalle.setCantidad(cantidad);
        detalle.setPrecioUnitario(producto.getPrecio());
        detalle.setSubtotal(producto.getPrecio() * cantidad);
        
        detalles.add(detalle);
        actualizarTabla();
        actualizarTotales();
        
        // Resetear controles
        spnCantidad.setValue(1);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (int i = 0; i < detalles.size(); i++) {
            DetalleCompra detalle = detalles.get(i);
            Producto producto = detalle.getProducto();
            Object[] fila = {
                producto.getNombre(),
                String.format("S/ %.2f", producto.getPrecio()),
                detalle.getCantidad(),
                String.format("S/ %.2f", detalle.getSubtotal()),
                "Eliminar"
            };
            modeloTabla.addRow(fila);
        }
    }

    private void actualizarTotales() {
        double total = detalles.stream()
            .mapToDouble(DetalleCompra::getSubtotal)
            .sum();
        int puntos = (int) (total / 10);
        
        lblTotal.setText(String.format("S/ %.2f", total));
        lblPuntosGanados.setText(puntos + " puntos");
    }

    private void registrarCompra(ActionEvent e) {
        if (clienteActual == null) {
            JOptionPane.showMessageDialog(this, "Primero busque un cliente", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (detalles.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de registrar esta compra?\n" +
            "Total: " + lblTotal.getText() + "\n" +
            "Puntos a ganar: " + lblPuntosGanados.getText(),
            "Confirmar Compra",
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            Compra compra = new Compra();
            compra.setCliente(clienteActual);
            compra.setDetalles(new ArrayList<>(detalles));
            
            if (compraController.registrarCompra(compra)) {
                JOptionPane.showMessageDialog(this, 
                    "✅ Compra registrada exitosamente\n" +
                    "Total: " + lblTotal.getText() + "\n" +
                    "Puntos ganados: " + lblPuntosGanados.getText(),
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "❌ Error al registrar la compra", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void limpiarFormulario() {
        limpiarDatosCliente();
        limpiarDetalles();
    }

    private void limpiarDatosCliente() {
        clienteActual = null;
        txtDniCliente.setText("");
        txtNombreCliente.setText("");
        txtPuntosCliente.setText("");
        txtDniCliente.requestFocus();
    }

    private void limpiarDetalles() {
        detalles.clear();
        actualizarTabla();
        actualizarTotales();
    }

    public void actualizarDatos() {
    // Recargar productos disponibles
    productos = compraController.obtenerProductosDisponibles();
    cargarProductos();
    
    // Limpiar formulario
    limpiarFormulario();
    
    System.out.println("✅ Datos actualizados en módulo de compras");
}

    // Clases internas para los botones en la tabla
    private class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
        public ButtonRenderer() {
            setOpaque(true);
            setText("Eliminar");
            setBackground(Color.RED);
            setForeground(Color.WHITE);
        }

        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            return this;
        }
    }

    private class ButtonEditor extends DefaultCellEditor {
        private JButton button;
        private int currentRow;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton("Eliminar");
            button.setOpaque(true);
            button.setBackground(Color.RED);
            button.setForeground(Color.WHITE);
            
            button.addActionListener(e -> {
                if (currentRow >= 0 && currentRow < detalles.size()) {
                    detalles.remove(currentRow);
                    actualizarTabla();
                    actualizarTotales();
                    fireEditingStopped();
                }
            });
        }

        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            currentRow = row;
            return button;
        }
    }
}