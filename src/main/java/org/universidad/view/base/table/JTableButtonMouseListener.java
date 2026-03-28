package org.universidad.view.base.table;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Clase que extiende MouseAdapter para manejar eventos de clic en una JTable, específicamente para identificar clics en columnas de edición y eliminación.
 * Permite asociar acciones personalizadas a través de la interfaz TableAction, facilitando la interacción con los botones de edición y eliminación en la tabla.
 */
public class JTableButtonMouseListener extends MouseAdapter {

    private final JTable table;
    private TableAction tableAction;

    public JTableButtonMouseListener(JTable table) {
        this.table = table;
    }

    public void setTableAction(TableAction tableAction) {
        this.tableAction = tableAction;
    }

    /**
     * Maneja el evento de clic del mouse en la tabla,
     * identificando si se hizo clic en las columnas de edición o eliminación y llamando a los métodos correspondientes del TableAction.
     * @param e El evento de clic del mouse que contiene la información sobre la posición del clic en la tabla.
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        int column = table.getColumnModel().getColumnIndexAtX(e.getX());
        int row = e.getY() / table.getRowHeight();

        if (row < table.getRowCount() && row >= 0 && column < table.getColumnCount() && column >= 0) {
            int editCol = table.getColumnCount() - 2;
            int deleteCol = table.getColumnCount() - 1;
            if (tableAction != null) {
                if (column == editCol) tableAction.onEdit(row);
                else if (column == deleteCol) tableAction.onDelete(row);
            }
        }
    }
}
