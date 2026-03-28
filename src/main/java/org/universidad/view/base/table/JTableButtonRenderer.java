package org.universidad.view.base.table;

import org.universidad.view.base.ViewUtilities;

import javax.swing.*;
import javax.swing.table.TableCellRenderer;
import java.awt.*;

/**
 * Clase que implementa TableCellRenderer para renderizar botones personalizados en una JTable.
 * Permite mostrar íconos de edición y eliminación en las columnas correspondientes, y ajusta el estilo de los botones según el estado de selección de la fila.
 */
public class JTableButtonRenderer implements TableCellRenderer {


    // Carga y escala los íconos de edición y eliminación para su uso en los botones de la tabla
    private final ImageIcon editIcon = ViewUtilities.scaleIcon("images/edit-icon.png", 16, 16);
    private final ImageIcon deleteIcon = ViewUtilities.scaleIcon("images/delete-icon.png", 16, 16);




    /**
     * Método que se llama para renderizar cada celda de la tabla, verificando si el valor es un JButton y configurando su apariencia según la columna y el estado de selección.
     * @param table La JTable que está solicitando el renderizado de la celda.
     * @param value El valor a ser renderizado, que se espera sea un JButton en las columnas de edición y eliminación.
     * @param isSelected Indica si la fila actual está seleccionada, lo que afecta el estilo del botón.
     * @param hasFocus Indica si la celda actual tiene el foco, lo que también puede afectar el estilo del botón.
     * @param row El índice de la fila que se está renderizando.
     * @param column El índice de la columna que se está renderizando.
     * @return Un componente JButton configurado con el ícono correspondiente y el estilo adecuado según el estado de selección.
     */
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        JButton button = (value instanceof JButton) ? (JButton) value : new JButton();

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
