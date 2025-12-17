package gm.interfaz;
import gm.datos.UsuariosDAO;
import gm.dominio.Usuario;
import javax.swing.*;
import java.awt.*;
import javax.swing.table.*;
import java.util.List;
import java.util.Vector;



public class VentanaPrincipal extends JFrame{
    //Creamos la instancia para el acceso a los datos
    private final UsuariosDAO usuariosDAO = new UsuariosDAO();
    private JTable tablaUsuarios;
    private DefaultTableModel modeloTabla;

    private void configurarTabla(){
        String [] columnas = {"ID","Nombre","Email","Telefono", "Acciones"};

        modeloTabla = new DefaultTableModel(null,columnas){
            @Override
            public boolean isCellEditable(int row,int column){
                return column == 4;
            }
        };

        tablaUsuarios = new JTable(modeloTabla);
        tablaUsuarios.setFillsViewportHeight(true);
        tablaUsuarios.setFont(new Font("Arial", Font.PLAIN, 16));
        tablaUsuarios.setRowHeight(30);
        TableColumnModel columnaModelo = tablaUsuarios.getColumnModel();
        columnaModelo.getColumn(4).setPreferredWidth(200);
        columnaModelo.getColumn(4).setCellRenderer(new BotonRenderizador());
        columnaModelo.getColumn(4).setCellEditor(new BotonEditor(tablaUsuarios, usuariosDAO, this));

    }

    public void cargarDatosTabla(){
        modeloTabla.setRowCount(0);
        List<Usuario> usuarios = usuariosDAO.listarUsuarios();

        for(Usuario u : usuarios){
            Vector<Object> fila = new Vector<>();
            fila.add(u.getIdUsuario());
            fila.add(u.getNombre());
            fila.add(u.getEmail());
            fila.add(u.getTelefono());
            fila.add("Acciones");

            modeloTabla.addRow(fila);
        }

    }

    public VentanaPrincipal() {

        //Configuracion de la ventana principal
        setTitle("Sistema de Usuarios");
        setSize(1200, 1000);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);

        //Configuracion de la ventana principal
        JLabel tituloLabel = new JLabel("Sistema de Gestión de Usuarios", SwingConstants.CENTER);
        tituloLabel.setFont(new Font("Arial", Font.BOLD, 38));
        tituloLabel.setForeground(new Color(50, 50, 50));

        topPanel.add(tituloLabel, BorderLayout.CENTER);

        //Configuracion del boton para crear usuario
        JButton botonAltaUsuario = new JButton("Crear usuario");
        botonAltaUsuario.setBackground(new Color(70, 130, 180));
        botonAltaUsuario.setForeground(Color.WHITE);
        botonAltaUsuario.setFont(new Font("Arial", Font.BOLD, 16));
        botonAltaUsuario.setBorderPainted(false);
        botonAltaUsuario.setFocusPainted(false);
        botonAltaUsuario.addActionListener(e -> {
            FormularioCrearUsuario formulario = new FormularioCrearUsuario(usuariosDAO,this);
            formulario.setVisible(true);
        });

        JPanel botonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        botonPanel.setOpaque(false);
        botonPanel.add(botonAltaUsuario);

        topPanel.add(botonPanel, BorderLayout.EAST);

        //Configuracion de la tabla para realizar la lectura de los usuarios
        configurarTabla();

        cargarDatosTabla();

        JScrollPane scrollPane = new JScrollPane(tablaUsuarios);
        add(scrollPane, BorderLayout.CENTER);


        //Configuramos el icono de la ventana
        try {
            ImageIcon icon = new ImageIcon(getClass().getResource("/img/usuarios_logo.png"));
            setIconImage(icon.getImage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void mostrarVentana() {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
