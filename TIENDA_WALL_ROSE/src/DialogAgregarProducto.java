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

public class DialogAgregarProducto extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtExistencias;

    public DialogAgregarProducto() {
        setTitle("Agregar Producto");
        setBounds(100, 100, 450, 380);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(255, 245, 248));
        contentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        contentPanel.setLayout(new GridLayout(5, 2, 10, 15));
        getContentPane().add(contentPanel, BorderLayout.CENTER);

        JLabel lblTitulo = new JLabel("Agregar Producto");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(173, 20, 87));

        JLabel lblCodigo = new JLabel("Código:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblPrecio = new JLabel("Precio:");
        JLabel lblExistencias = new JLabel("Existencias:");

        txtCodigo = new JTextField();
        txtNombre = new JTextField();
        txtPrecio = new JTextField();
        txtExistencias = new JTextField();

        contentPanel.add(lblTitulo);
        contentPanel.add(new JLabel(""));

        contentPanel.add(lblCodigo);
        contentPanel.add(txtCodigo);

        contentPanel.add(lblNombre);
        contentPanel.add(txtNombre);

        contentPanel.add(lblPrecio);
        contentPanel.add(txtPrecio);

        contentPanel.add(lblExistencias);
        contentPanel.add(txtExistencias);

        JPanel buttonPane = new JPanel();
        buttonPane.setBackground(new Color(255, 245, 248));
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBackground(new Color(236, 64, 122));
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        buttonPane.add(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        buttonPane.add(btnCancelar);

        btnGuardar.addActionListener(e -> guardarProducto());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardarProducto() {
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String precioTexto = txtPrecio.getText().trim();
            String existenciasTexto = txtExistencias.getText().trim();

            if (codigo.isEmpty() || nombre.isEmpty() || precioTexto.isEmpty() || existenciasTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.");
                return;
            }

            double precio = Double.parseDouble(precioTexto);
            int existencias = Integer.parseInt(existenciasTexto);

            if (precio <= 0) {
                JOptionPane.showMessageDialog(this, "El precio debe ser mayor a 0.");
                return;
            }

            if (existencias < 0) {
                JOptionPane.showMessageDialog(this, "Las existencias no pueden ser negativas.");
                return;
            }

            Controladora control = Controladora.getInstancia();

            boolean agregado = control.agregarProducto(codigo, nombre, precio, existencias);

            if (agregado) {
                JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Ya existe un producto con ese código.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Precio o existencias inválidas.");
        }
    }
}