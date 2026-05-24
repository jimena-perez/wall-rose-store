import java.awt.EventQueue;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.SystemColor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable table;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    VentanaPrincipal frame = new VentanaPrincipal();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public VentanaPrincipal() {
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

        JButton btnClientes = new JButton("Clientes");
        btnClientes.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClientes.setForeground(Color.WHITE);
        btnClientes.setBackground(new Color(236, 64, 122));
        panelLateral.add(btnClientes);

        JButton btnProductos = new JButton("Productos");
        btnProductos.setForeground(Color.WHITE);
        btnProductos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnProductos.setBackground(new Color(236, 64, 122));
        panelLateral.add(btnProductos);

        JButton btnNuevaOrden = new JButton("Nueva Orden");
        btnNuevaOrden.setForeground(Color.WHITE);
        btnNuevaOrden.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnNuevaOrden.setBackground(new Color(236, 64, 122));
        panelLateral.add(btnNuevaOrden);

        JButton btnOrdenes = new JButton("Órdenes");
        btnOrdenes.setForeground(Color.WHITE);
        btnOrdenes.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnOrdenes.setBackground(new Color(236, 64, 122));
        panelLateral.add(btnOrdenes);

        JButton btnGuardarDatos = new JButton("Guardar Datos");
        btnGuardarDatos.setForeground(Color.WHITE);
        btnGuardarDatos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnGuardarDatos.setBackground(new Color(236, 64, 122));
        panelLateral.add(btnGuardarDatos);

        JPanel panel = new JPanel();
        panel.setBackground(SystemColor.info);
        contentPane.add(panel, BorderLayout.CENTER);
        panel.setLayout(new BorderLayout(0, 0));

        JScrollPane scrollPane = new JScrollPane();
        panel.add(scrollPane, BorderLayout.CENTER);

        table = new JTable();
        table.setRowHeight(28);
        table.setModel(new DefaultTableModel(
            new Object[][] {
            },
            new String[] {
                "ID", "Nombre", "Dato Extra"
            }
        ));
        scrollPane.setViewportView(table);
    }
}