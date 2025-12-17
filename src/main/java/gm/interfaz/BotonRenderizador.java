package gm.interfaz;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.TableCellRenderer;

public class BotonRenderizador extends JPanel implements TableCellRenderer {

    private final JButton editar = new JButton("Editar");
    private final JButton eliminar = new JButton("Eliminar");

    public BotonRenderizador() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0));

        editar.setForeground(Color.BLUE);
        eliminar.setForeground(Color.RED);

        add(editar);
        add(eliminar);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value,boolean isSelected, boolean hasFocus, int row, int column) {

        if (isSelected) {
            setBackground(table.getSelectionBackground());
        } else {
            setBackground(table.getBackground());
        }
        return this;
    }
}