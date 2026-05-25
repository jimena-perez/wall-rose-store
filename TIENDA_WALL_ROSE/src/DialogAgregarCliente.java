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

public class DialogAgregarCliente extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();

    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtEmail;

    public DialogAgregarCliente() {
        setTitle("Agregar Cliente");
        setBounds(100, 100, 450, 330);
        setLocationRelativeTo(null);
        setModal(true);

        getContentPane().setLayout(new BorderLayout());

        contentPanel.setBackground(new Color(255, 245, 248));
        contentPanel.setBorder(new EmptyBorder(20, 25, 20, 25));
        contentPanel.setLayout(new GridLayout(4, 2, 10, 15));
        getContentPane().add(contentPanel, BorderLayout.CENTER);

        JLabel lblTitulo = new JLabel("Agregar Cliente");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(173, 20, 87));

        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblEmail = new JLabel("Email:");

        txtId = new JTextField();
        txtNombre = new JTextField();
        txtEmail = new JTextField();

        contentPanel.add(lblTitulo);
        contentPanel.add(new JLabel(""));

        contentPanel.add(lblId);
        contentPanel.add(txtId);

        contentPanel.add(lblNombre);
        contentPanel.add(txtNombre);

        contentPanel.add(lblEmail);
        contentPanel.add(txtEmail);

        JPanel buttonPane = new JPanel();
        buttonPane.setBackground(new Color(255, 245, 248));
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setBackground(new Color(236, 64, 122));
        btnGuardar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        buttonPane.add(btnGuardar);
        getRootPane().setDefaultButton(btnGuardar);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        buttonPane.add(btnCancelar);

        btnGuardar.addActionListener(e -> guardarCliente());
        btnCancelar.addActionListener(e -> dispose());
    }

    private void guardarCliente() {
        String id = txtId.getText().trim();
        String nombre = txtNombre.getText().trim();
        String email = txtEmail.getText().trim();

        if (id.isEmpty() || nombre.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos.");
            return;
        }

        if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(this, "Ingrese un correo válido.");
            return;
        }

        if (nombre.length() < 2) {
            JOptionPane.showMessageDialog(this, "El nombre debe tener al menos 2 letras.");
            return;
        }

        Controladora control = Controladora.getInstancia();
        boolean agregado = control.agregarCliente(id, nombre, email);

        if (agregado) {
            JOptionPane.showMessageDialog(this, "Cliente agregado correctamente.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Ya existe un cliente con ese ID.");
        }
    }
}