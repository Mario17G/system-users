package gm.interfaz;
import gm.datos.UsuariosDAO;
import gm.dominio.Usuario;
import javax.swing.*;
import java.awt.*;


public class FormularioEditarUsuario extends JFrame {
    private JTextField campoNombre;
    private JTextField campoEmail;
    private JTextField campoTelefono;
    private UsuariosDAO usuariosDAO;
    private VentanaPrincipal ventanaPrincipal;

    private void editarUsuario(Usuario usuario){
        String nombre = campoNombre.getText();
        String email = campoEmail.getText();
        String telefono = campoTelefono.getText();

        if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        usuario.setNombre(nombre);
        usuario.setEmail(email);
        usuario.setTelefono(telefono);

        boolean modificado = usuariosDAO.modificarUsuario(usuario);

        if (modificado) {

            JOptionPane.showMessageDialog(this,
                    "El Se ha modificado al usuario exitosamente",
                    "Usuario modificado exitosamente", JOptionPane.INFORMATION_MESSAGE);
            dispose();

            ventanaPrincipal.cargarDatosTabla();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Error al modificar usuario. Verifique la conexión a la base de datos.",
                    "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }

    }

    public FormularioEditarUsuario(UsuariosDAO usuariosDAO, Usuario usuario,VentanaPrincipal ventanaPrincipal){
        this.usuariosDAO = usuariosDAO;
        this.ventanaPrincipal = ventanaPrincipal;
        campoNombre = new JTextField(200);
        campoEmail = new JTextField(254);
        campoTelefono = new JTextField(20);

        setTitle("Formulario Para la Modificación de Usuario");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel tituloLabel = new JLabel("MODIFICAR USUARIO", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(50, 50, 50));

        JPanel tituloPanel = new JPanel(new BorderLayout());
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0)); // Padding
        tituloPanel.add(tituloLabel, BorderLayout.CENTER);

        add(tituloPanel, BorderLayout.NORTH);


        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        campoNombre.setText(usuario.getNombre());
        campoEmail.setText(usuario.getEmail());
        campoTelefono.setText(usuario.getTelefono());


        JLabel labelNombre = new JLabel("Nombre:");
        JLabel labelEmail = new JLabel("Email:");
        JLabel labelTelefono = new JLabel("Telefono:");

        JButton botonModificar = new JButton("Modificar");
        JButton botonRegresar = new JButton("Regresar");


        panelFormulario.add(labelNombre);
        panelFormulario.add(campoNombre);
        panelFormulario.add(labelEmail);
        panelFormulario.add(campoEmail);
        panelFormulario.add(labelTelefono);
        panelFormulario.add(campoTelefono);
        panelFormulario.add(botonModificar);
        panelFormulario.add(botonRegresar);

        botonModificar.addActionListener(e -> {
            editarUsuario(usuario);
        });

        botonRegresar.addActionListener(e -> {
            dispose();
        });

        add(panelFormulario);

        //Configuramos el icono de la ventana
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/img/usuarios_logo.png"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
