package org.universidad.view.employee;

import org.universidad.model.employee.Employee;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;
import org.universidad.view.base.table.GenericTable;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyVetoException;

public class EmployeeTable extends GenericTable {


    private JInternalFrame internalFrame;
    private JPanel panel;


    public EmployeeTable() {
        super(new String[]{
                "Nombre",
                "Identificación",
                "Edad",
                "Jornada",
                "Tiempo en la empresa",
                "Descuento en tienda",
                "Descuento en centros recreacionales"

        }, new Employee[][]{});
        this.init();

    }


    private void init() {
        this.internalFrame = WindowUtilities.createInternalFrame("Empleados actuales", 800, 800);
        this.panel = new JPanel(new BorderLayout(10, 10));
        this.panel.add(ViewUtilities.createMainTitle("Empleados actuales"), BorderLayout.NORTH);
        this.panel.add(scrollPane, BorderLayout.CENTER);
        this.internalFrame.add(panel);

    }


    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }


    public void makeVisible() {
        this.internalFrame.setVisible(true);
        this.internalFrame.toFront();
    }


}
