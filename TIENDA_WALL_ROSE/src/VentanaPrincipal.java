import java.awt.EventQueue;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.SystemColor;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;
    private Controladora control;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                VentanaPrincipal frame = new VentanaPrincipal();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public VentanaPrincipal() {
        control = Controladora.getInstancia();

        setTitle("TIENDA WALL ROSE");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1100, 700);
        setLocationRelativeTo(null);

        contentPane = new JPanel();
        contentPane.setBackground(Color.WHITE);
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(new BorderLayout(0, 0));
        setContentPane(contentPane);

        JPanel panelLateral = new JPanel();
        panelLateral.setBackground(new Color(252, 228, 236));
        panelLateral.setPreferredSize(new Dimension(220, 0));
        panelLateral.setLayout(new BoxLayout(panelLateral, BoxLayout.Y_AXIS));
        contentPane.add(panelLateral, BorderLayout.WEST);

        JLabel lblTitulo = new JLabel("  WALL ROSE");
        lblTitulo.setForeground(new Color(173, 20, 87));
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        panelLateral.add(lblTitulo);

        JButton btnClientes = crearBotonMenu("Clientes");
        panelLateral.add(btnClientes);

        JButton btnAgregarCliente = crearBotonMenu("Agregar Cliente");
        panelLateral.add(btnAgregarCliente);

        JButton btnProductos = crearBotonMenu("Productos");
        panelLateral.add(btnProductos);

        JButton btnAgregarProducto = crearBotonMenu("Agregar Producto");
        panelLateral.add(btnAgregarProducto);

        JButton btnNuevaOrden = crearBotonMenu("Nueva Orden");
        panelLateral.add(btnNuevaOrden);

        JButton btnOrdenes = crearBotonMenu("Órdenes");
        panelLateral.add(btnOrdenes);

        JButton btnGuardarDatos = crearBotonMenu("Guardar Datos");
        panelLateral.add(btnGuardarDatos);

        JPanel panel = new JPanel();
        panel.setBackground(SystemColor.info);
        panel.setLayout(new BorderLayout(0, 0));
        contentPane.add(panel, BorderLayout.CENTER);

        JScrollPane scrollPane = new JScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        table = new JTable();
        table.setRowHeight(28);
        scrollPane.setViewportView(table);

        btnClientes.addActionListener(e -> mostrarClientes());
        btnProductos.addActionListener(e -> mostrarProductos());
        btnOrdenes.addActionListener(e -> mostrarOrdenes());

        btnAgregarCliente.addActionListener(e -> {
            DialogAgregarCliente dialog = new DialogAgregarCliente();
            dialog.setVisible(true);
            mostrarClientes();
        });

        btnAgregarProducto.addActionListener(e -> {
            DialogAgregarProducto dialog = new DialogAgregarProducto();
            dialog.setVisible(true);
            mostrarProductos();
        });

        btnGuardarDatos.addActionListener(e -> {
            control.guardarDatos();
            JOptionPane.showMessageDialog(
                this,
                "Datos guardados correctamente.",
                "Guardar datos",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        btnNuevaOrden.addActionListener(e -> {
            DialogNuevaOrden dialog = new DialogNuevaOrden();
            dialog.setVisible(true);
            mostrarOrdenes();
        });

        mostrarClientes();
    }

    private JButton crearBotonMenu(String texto) {
        JButton boton = new JButton(texto);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Segoe UI", Font.BOLD, 14));
        boton.setBackground(new Color(236, 64, 122));
        boton.setFocusPainted(false);
        return boton;
    }

    private void mostrarClientes() {
        DefaultTableModel modelo = new DefaultTableModel(
            new String[] {"ID", "Nombre", "Email"}, 0
        );

        for (Cliente cliente : control.getClientes()) {
            modelo.addRow(new Object[] {
                cliente.getId(),
                cliente.getNombre(),
                cliente.getEmail()
            });
        }

        table.setModel(modelo);
    }

    private void mostrarProductos() {
        DefaultTableModel modelo = new DefaultTableModel(
            new String[] {"Código", "Nombre", "Precio", "Existencias"}, 0
        );

        for (Producto producto : control.getProductos()) {
            modelo.addRow(new Object[] {
                producto.getCodigo(),
                producto.getNombre(),
                producto.getPrecio(),
                producto.getExistencias()
            });
        }

        table.setModel(modelo);
    }

    private void mostrarOrdenes() {
        DefaultTableModel modelo = new DefaultTableModel(
            new String[] {"ID Orden", "Cliente", "Total"}, 0
        );

        for (OrdenCompra orden : control.getOrdenes()) {
            modelo.addRow(new Object[] {
                orden.getId(),
                orden.getCliente().getNombre(),
                orden.getTotal()
            });
        }

        table.setModel(modelo);
    }
}