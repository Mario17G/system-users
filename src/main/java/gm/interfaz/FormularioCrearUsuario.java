package gm.interfaz;
import gm.datos.UsuariosDAO;
import gm.dominio.Usuario;
import javax.swing.*;
import java.awt.*;

public class FormularioCrearUsuario extends JFrame {
    private JTextField campoNombre;
    private JTextField campoEmail;
    private JTextField campoTelefono;
    private UsuariosDAO usuariosDAO;
    private VentanaPrincipal ventanaPrincipal;

    private void guardarUsuario(){
        String nombre = campoNombre.getText();
        String email = campoEmail.getText();
        String telefono = campoTelefono.getText();

        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setNombre(nombre);
        nuevoUsuario.setEmail(email);
        nuevoUsuario.setTelefono(telefono);


        if (nombre.isEmpty() || email.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe completar todos los campos.", "Error de Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }


        boolean agregado = usuariosDAO.agregarUsuario(nuevoUsuario);

        if (agregado) {

            JOptionPane.showMessageDialog(this,
                    "El usuario " + nombre + " ha sido guardado exitosamente.",
                    "Usuario guardado exitosamente", JOptionPane.INFORMATION_MESSAGE);
            dispose();

            ventanaPrincipal.cargarDatosTabla();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Error al guardar el usuario. Verifique la conexión a la base de datos.",
                    "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    public FormularioCrearUsuario(UsuariosDAO usuariosDAO, VentanaPrincipal ventanaPrincipal){
        this.usuariosDAO = usuariosDAO;
        this.ventanaPrincipal = ventanaPrincipal;

        setTitle("Formulario de Creación de Usuario");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel tituloLabel = new JLabel("REGISTRAR NUEVO USUARIO", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(50, 50, 50));

        JPanel tituloPanel = new JPanel(new BorderLayout());
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0)); // Padding
        tituloPanel.add(tituloLabel, BorderLayout.CENTER);

        add(tituloPanel, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));


        JLabel labelNombre = new JLabel("Nombre:");
        campoNombre = new JTextField(200);
        JLabel labelEmail = new JLabel("Email:");
        campoEmail = new JTextField(254);
        JLabel labelTelefono = new JLabel("Telefono:");
        campoTelefono = new JTextField(20);

        JButton botonGuardar = new JButton("Guardar");
        JButton botonRegresar = new JButton("Regresar");


        panelFormulario.add(labelNombre);
        panelFormulario.add(campoNombre);
        panelFormulario.add(labelEmail);
        panelFormulario.add(campoEmail);
        panelFormulario.add(labelTelefono);
        panelFormulario.add(campoTelefono);
        panelFormulario.add(botonGuardar);
        panelFormulario.add(botonRegresar);

        botonGuardar.addActionListener(e -> {
            guardarUsuario();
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


