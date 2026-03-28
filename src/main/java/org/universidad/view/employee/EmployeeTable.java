package org.universidad.view.employee;

import org.universidad.model.employee.Employee;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;
import org.universidad.view.base.table.GenericTable;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyVetoException;
import java.util.List;

/**
 * Clase que representa una tabla visual para mostrar la información de los empleados actuales.
 * Extiende la clase GenericTable para proporcionar una estructura de tabla personalizada con columnas específicas para los atributos de los empleados.
 * Permite actualizar los datos de la tabla según la lista de empleados proporcionada y mostrar el marco interno que contiene la tabla.
 */
public class EmployeeTable extends GenericTable {


    private JInternalFrame internalFrame;
    private JPanel panel;


    /**
     * Constructor que inicializa la tabla de empleados, creando un marco interno y configurando el diseño del panel principal que contiene el título y la tabla para mostrar la información de los empleados actuales.
     */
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


    /**
     * Inicializa el marco interno y el panel principal para mostrar la tabla de empleados actuales, configurando el diseño del panel con un título y agregando la tabla dentro de un JScrollPane para permitir la visualización de datos de manera organizada y accesible.
     */
    private void init() {
        this.internalFrame = WindowUtilities.createInternalFrame("Empleados actuales", 800, 800);
        this.panel = new JPanel(new BorderLayout(10, 10));
        this.panel.add(ViewUtilities.createMainTitle("Empleados actuales"), BorderLayout.NORTH);
        this.panel.add(scrollPane, BorderLayout.CENTER);
        this.internalFrame.add(panel);

    }


    /**
     * Obtiene el marco interno que contiene la tabla de empleados actuales, permitiendo acceder a este componente para mostrarlo o manipularlo según sea necesario en la aplicación.
     * @return
     */
    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }


    /**
     * Hace visible el marco interno que contiene la tabla de empleados actuales, asegurándose de que esté seleccionado y al frente de otras ventanas internas, y desiconizándolo si está minimizado.
     */
    public void makeVisible() {
        try {
            this.internalFrame.setVisible(true);
            this.internalFrame.setSelected(true);
            this.internalFrame.toFront();
            if (this.internalFrame.isIcon()) {
                this.internalFrame.setIcon(false);
            }
        } catch (java.beans.PropertyVetoException e) {
            e.printStackTrace();
        }
    }


    /**
     * Actualiza los datos de la tabla de empleados actuales según la lista de empleados proporcionada, llenando cada fila de la tabla con la información correspondiente a cada empleado, incluyendo su nombre, identificación, edad, jornada laboral, tiempo en la empresa y descuentos aplicables.
     * @param employees La lista de empleados que se utilizará para actualizar los datos en la tabla.
     */
    public void updateEmployeeData(List<Employee> employees) {
        Object[][] data = new Object[employees.size()][7];

        for (int i = 0; i < employees.size(); i++) {
            Employee e = employees.get(i);
            data[i][0] = e.getName();
            data[i][1] = e.getIdentification();
            data[i][2] = e.getAge();
            data[i][3] = e.getShift() != null ? e.getShift().getValue() : "";
            data[i][4] = e.getWorkingTime();
            data[i][5] = e.getEmployeeDiscount() != null
                    ? String.format("%.0f%%", e.getEmployeeDiscount().getStoreDiscount() * 100) : "0%";
            data[i][6] = e.getEmployeeDiscount() != null
                    ? String.format("%.0f%%", e.getEmployeeDiscount().getRecreationCenterDiscount() * 100) : "0%";
        }

        this.updateData(data);
    }




}
