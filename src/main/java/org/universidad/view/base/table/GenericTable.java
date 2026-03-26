package org.universidad.view.base.table;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

/**
 * Clase genérica para crear tablas personalizadas con estilos específicos.
 * Permite agregar filas dinámicamente y configurar el diseño de la tabla.
 */
public class GenericTable {


    protected JScrollPane scrollPane;
    /** Atributos para la tabla y su modelo de datos */
    protected JTable currentTable;

    /** El modelo de datos que se utilizará para la tabla, permitiendo agregar filas dinámicamente */
    private DefaultTableModel model;

    /**
     * Constructor que inicializa la tabla con los nombres de las columnas y los datos iniciales.
     * @param columnNames Un arreglo de Strings que representa los nombres de las columnas de la tabla.
     * @param initialData Un arreglo bidimensional de Strings que representa los datos iniciales de la tabla, donde cada subarreglo corresponde a una fila.
     */
    public GenericTable(String[] columnNames, Object[][] initialData) {
        this.model = new DefaultTableModel(initialData, columnNames);
        this.currentTable = new JTable(model);
        this.configureButtons();
        setStyles();
        this.scrollPane = new JScrollPane(currentTable);
    }



    private void setStyles() {
        currentTable.getTableHeader().setBackground(new Color(252, 103, 4));
        currentTable.getTableHeader().setForeground(Color.WHITE);
        currentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        currentTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        currentTable.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        currentTable.setFont(new Font("Arial", Font.PLAIN, 14));

        currentTable.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : new Color(252,202,169));
                }

                return c;
            }
        });
    }



    private void configureButtons(){
        model.addColumn("Editar");
        this.currentTable.getColumn("Editar").setCellRenderer(new JTableButtonRenderer());
        model.addColumn("Eliminar");
        this.currentTable.getColumn("Eliminar").setCellRenderer(new JTableButtonRenderer());


        this.currentTable.addMouseListener(new JTableButtonMouseListener(this.currentTable));

    }


    private void updateData(Object[][] newData) {
        int actionColumns = 2;


        model.setRowCount(0);

        for (Object[] row : newData) {
            Object[] fullRow = new Object[row.length + actionColumns];
            System.arraycopy(row, 0, fullRow, 0, row.length);

            // Las últimas dos columnas son botones
            fullRow[fullRow.length - 2] = new JButton(); // Editar
            fullRow[fullRow.length - 1] = new JButton(); // Eliminar

            model.addRow(fullRow);
        }
    }
}