package org.universidad.controller;

import org.universidad.view.main.AboutUsView;
import org.universidad.view.main.MainView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Controlador principal que maneja la navegación entre las diferentes vistas del sistema.
 */
public class MainController implements ActionListener {

    // Referencias a las vistas y controladores necesarios para manejar las acciones del menú principal
    private MainView mainView;
    private final EmployeeController employeeController;
    private final ProductController productController;
    private final AboutUsView aboutUsView;

    // Constructor que inicializa las referencias a las vistas y controladores, y configura los listeners para el menú principal
    public MainController(
            MainView mainView,
            EmployeeController employeeController,
            ProductController productController,
            AboutUsView aboutUsView
    ) {
        this.mainView = mainView;
        this.employeeController = employeeController;
        this.productController = productController;
        this.aboutUsView = aboutUsView;
        this.setupMenuListeners();
    }

    /**
        * Configura los listeners para cada item del menú principal, de modo que cada acción del menú sea manejada por este controlador.
     */
    private void setupMenuListeners() {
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

    /**
     * Maneja las acciones del menú principal, redirigiendo a los controladores correspondientes según la opción seleccionada por el usuario.
     * @param e  El evento de acción generado por la selección de un item del menú
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        System.out.println("Acción seleccionada: " + command);

        String lower = command.toLowerCase();
        if (lower.contains("empleado")) {
            employeeController.manageEmployeeMenu(command);
        } else if (lower.contains("producto")) {
            productController.manageProductMenu(command);
        } else if (lower.contains("autor")) {
            aboutUsView.showAuthorInfo();
            aboutUsView.makeVisible();
        } else if (lower.contains("universidad")) {
            aboutUsView.showUniversityInfo();
            aboutUsView.makeVisible();
        }
    }
}
