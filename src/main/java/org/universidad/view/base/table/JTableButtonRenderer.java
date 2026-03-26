package org.universidad.view.base.table;

import org.universidad.view.base.ViewUtilities;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

public class JTableButtonRenderer implements TableCellRenderer {


    private final ImageIcon editIcon = ViewUtilities.scaleIcon("images/edit-icon.png", 16, 16);
    private final ImageIcon deleteIcon = ViewUtilities.scaleIcon("images/delete-icon.png", 16, 16);


    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JButton button = (JButton)value;

        if (column == table.getColumn("Editar").getModelIndex()) {
            button.setIcon(editIcon);
        } else if (column == table.getColumn("Eliminar").getModelIndex()) {
            button.setIcon(deleteIcon);
        }


        if (isSelected) {
            button.setForeground(table.getSelectionForeground());
            button.setBackground(table.getSelectionBackground());
        } else {
            button.setForeground(table.getForeground());
            button.setBackground(UIManager.getColor("Button.background"));
        }

        button.setText("");
        button.setHorizontalAlignment(SwingConstants.CENTER);
        return button;
    }
}
