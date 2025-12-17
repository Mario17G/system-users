package gm.interfaz;
import gm.datos.UsuariosDAO;
import gm.dominio.Usuario;
import javax.swing.*;
import java.awt.*;


public class FormularioEliminarUsuario extends JFrame{
    private UsuariosDAO usuariosDAO;
    private VentanaPrincipal ventanaPrincipal;

    private void eliminarUsuario(Usuario usuario){
        String nombre = usuario.getNombre();
        boolean eliminado = usuariosDAO.eliminarUsuario(usuario);

        if (eliminado) {

            JOptionPane.showMessageDialog(this,
                    "Se ha eliminado al usuario: "+nombre +"exitosamente",
                    "Usuario eliminado exitosamente", JOptionPane.INFORMATION_MESSAGE);
            dispose();

            ventanaPrincipal.cargarDatosTabla();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Error al modificar usuario. Verifique la conexión a la base de datos.",
                    "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }

    public FormularioEliminarUsuario(UsuariosDAO usuariosDAO, Usuario usuario, VentanaPrincipal ventanaPrincipal){
        this.usuariosDAO = usuariosDAO;
        this.ventanaPrincipal = ventanaPrincipal;

        String nombreUsuario = usuario.getNombre();

        setTitle("Formulario Para Eliminar Usuario");
        setSize(1000, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JLabel tituloLabel = new JLabel("Confirme para elimnar a " + nombreUsuario + " del sistema", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 24));
        tituloLabel.setForeground(new Color(50, 50, 50));

        JPanel tituloPanel = new JPanel(new BorderLayout());
        tituloPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0)); // Padding
        tituloPanel.add(tituloLabel, BorderLayout.CENTER);

        add(tituloPanel, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton botonEliminar = new JButton("Eliminar");
        JButton botonRegresar = new JButton("Regresar");

        panelFormulario.add(botonEliminar);
        panelFormulario.add(botonRegresar);

        botonEliminar.addActionListener(e -> {
            eliminarUsuario(usuario);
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
