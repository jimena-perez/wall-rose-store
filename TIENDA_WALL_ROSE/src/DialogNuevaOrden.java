import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class DialogNuevaOrden extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();

    private JTextField txtIdCliente;
    private JTextField txtCodigoProducto;
    private JTextField txtCantidad;

    public DialogNuevaOrden() {
        setTitle("Nueva Orden");
        setBounds(100, 100, 450, 350);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());
        contentPanel.setBackground(new Color(255, 245, 248));
        contentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        contentPanel.setLayout(new GridLayout(4, 2, 10, 15));
        getContentPane().add(contentPanel, BorderLayout.CENTER);

        JLabel lblTitulo = new JLabel("Nueva Orden");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(173, 20, 87));

        JLabel lblIdCliente = new JLabel("ID Cliente:");
        JLabel lblCodigoProducto = new JLabel("Código Producto:");
        JLabel lblCantidad = new JLabel("Cantidad:");

        txtIdCliente = new JTextField();
        txtCodigoProducto = new JTextField();
        txtCantidad = new JTextField();

        contentPanel.add(lblTitulo);
        contentPanel.add(new JLabel(""));

        contentPanel.add(lblIdCliente);
        contentPanel.add(txtIdCliente);

        contentPanel.add(lblCodigoProducto);
        contentPanel.add(txtCodigoProducto);

        contentPanel.add(lblCantidad);
        contentPanel.add(txtCantidad);

        JPanel buttonPane = new JPanel();
        buttonPane.setBackground(new Color(255, 245, 248));
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnCrear = new JButton("Crear Orden");
        btnCrear.setForeground(Color.WHITE);
        btnCrear.setBackground(new Color(236, 64, 122));
        btnCrear.setFont(new Font("Segoe UI", Font.BOLD, 13));
        buttonPane.add(btnCrear);
        getRootPane().setDefaultButton(btnCrear);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        buttonPane.add(btnCancelar);

        btnCrear.addActionListener(e -> crearOrden());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void crearOrden() {
        try {
            String idCliente = txtIdCliente.getText();
            String codigoProducto = txtCodigoProducto.getText();
            int cantidad = Integer.parseInt(txtCantidad.getText());

            Controladora control = Controladora.getInstancia();

            OrdenCompra orden = control.crearOrden(idCliente);

            if (orden != null) {
                boolean agregado = control.agregarProductoAOrden(
                    orden.getId(),
                    codigoProducto,
                    cantidad
                );

                if (agregado) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Orden creada correctamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(
                        this,
                        "No se pudo agregar el producto. Revise código o existencias.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            } else {
                JOptionPane.showMessageDialog(
                    this,
                    "Cliente no encontrado.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "La cantidad debe ser un número entero.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}