package gm.interfaz;
import gm.datos.UsuariosDAO;
import gm.dominio.Usuario;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.TableCellEditor;
import java.awt.*;

public class BotonEditor extends AbstractCellEditor implements TableCellEditor, ActionListener {
    private final JPanel panel;
    private final JButton editar;
    private final JButton eliminar;
    private final JTable tabla;
    private final UsuariosDAO usuariosDAO;
    private final VentanaPrincipal principal;

    private int filaSeleccionada;

    public BotonEditor(JTable tabla, UsuariosDAO usuariosDAO, VentanaPrincipal principal) {
        this.tabla = tabla;
        this.usuariosDAO = usuariosDAO;
        this.principal = principal;

        panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));

        editar = new JButton("Editar");
        eliminar = new JButton("Eliminar");

        editar.setForeground(Color.BLUE);
        eliminar.setForeground(Color.RED);

        editar.addActionListener(this);
        eliminar.addActionListener(this);

        panel.add(editar);
        panel.add(eliminar);
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        filaSeleccionada = row;
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return "";
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        fireEditingStopped();

        int idUsuario = (int) tabla.getValueAt(filaSeleccionada, 0);

        Usuario usuarioAfectado = usuariosDAO.obtenerUsuarioPorId(idUsuario);

        if (usuarioAfectado == null) {
            JOptionPane.showMessageDialog(tabla, "Error: No se pudo obtener la información del usuario.",
                    "Error de Datos", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (e.getSource() == editar) {

            FormularioEditarUsuario formulario = new FormularioEditarUsuario(usuariosDAO, usuarioAfectado, principal);
            formulario.setVisible(true);

        } else if (e.getSource() == eliminar) {

            FormularioEliminarUsuario formulario = new FormularioEliminarUsuario(usuariosDAO, usuarioAfectado, principal);
            formulario.setVisible(true);
        }
    }

}