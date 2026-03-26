package org.universidad.controller;

import org.universidad.model.employee.Employee;
import org.universidad.view.employee.EmployeeTable;

import javax.swing.*;

public class EmployeeController {


    private JDesktopPane desktopPane;
    private Employee[][] employeeData = new Employee[][]{};
    private final EmployeeTable employeeTable;



    public EmployeeController(EmployeeTable employeeTable) {
        this.employeeTable = employeeTable;

    }



    /**
     * Maneja las opciones del menú de Empleados
     */
    public  void manageEmployeeMenu(String option) {
        switch (option) {
            case "Gestionar empleados actuales":
                System.out.println("Abriendo gestión de empleados...");
                this.employeeTable.makeVisible();
                break;
            case "Registrar nuevo empleado":
                System.out.println("Abriendo formulario de nuevo empleado...");
                break;
            case "Ver reporte de empleados":
                System.out.println("Mostrando reporte de empleados...");
                break;
        }
    }
}
