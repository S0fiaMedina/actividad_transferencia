package org.universidad.view.employee;

import org.universidad.model.employee.EmployeeShift;
import org.universidad.view.base.GenericForm;
import org.universidad.view.base.ViewUtilities;

import javax.swing.*;
import java.awt.*;

public class EmployeeForm extends  JPanel  {


    private static final String[] EMPLOYEE_SHIFTS = {EmployeeShift.MORNING.getValue(), EmployeeShift.NIGHT.getValue() };




    public EmployeeForm() {
        setLayout(new GridLayout(2,4,10,10));
        this.buildForm();
    }


    private void buildForm() {
        add(ViewUtilities.createLabel("Nombre del empleado:"));
        add(ViewUtilities.createTextField(1));
        add(ViewUtilities.createLabel("Numero de identificación:"));
        add(ViewUtilities.createTextField(1));
        add(ViewUtilities.createLabel("Edad:"));
        add(ViewUtilities.createTextField(1));
        add(ViewUtilities.createLabel("Jornada en la que trabaja:"));
        add(ViewUtilities.createSelect(EMPLOYEE_SHIFTS));
        add(ViewUtilities.createLabel("Años que lleva trabajando:"));
        add(ViewUtilities.createTextField(1));


    }
}
