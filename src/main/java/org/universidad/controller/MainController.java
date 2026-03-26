package org.universidad.controller;

import org.universidad.view.employee.EmployeeTable;
import org.universidad.view.main.MainView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainController implements  ActionListener{




    private MainView mainView;
    private final EmployeeController employeeController;



    public MainController(
            MainView mainView,
            EmployeeController employeeController
    ) {
        this.mainView = mainView;
        this.employeeController = employeeController;
        this.setupMenuListeners();
    }

    private void setupMenuListeners() {
        // Asignar listener a todos los ítems del menú
        for (int i = 0; i < mainView.getMainMenu().getMenuCount(); i++) {
            JMenu menu = mainView.getMainMenu().getMenu(i);
            for (int j = 0; j < menu.getItemCount(); j++) {
                JMenuItem item = menu.getItem(j);
                if (item != null) {
                    item.addActionListener(this);
                }
            }
        }
    }



    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        System.out.println("Acción seleccionada: " + command);

        if(command.contains("empleado")) {
            employeeController.manageEmployeeMenu(command);
        } else if (command.equals("producto")) {
            employeeController.manageEmployeeMenu(command);
        } else if (command.equals("informacion")) {
            employeeController.manageEmployeeMenu(command);
        }
    }


}
