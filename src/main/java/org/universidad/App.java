package org.universidad;

import org.universidad.controller.EmployeeController;
import org.universidad.controller.MainController;
import org.universidad.controller.ProductController;
import org.universidad.view.employee.EmployeeForm;
import org.universidad.view.employee.EmployeeReport;
import org.universidad.view.employee.EmployeeTable;
import org.universidad.view.main.AboutUsView;
import org.universidad.view.main.MainView;
import org.universidad.view.product.ProductForm;
import org.universidad.view.product.ProductReport;
import org.universidad.view.product.ProductTable;

/**
 * Punto de entrada de la aplicación de gestión universitaria.
 *
 * <p>Inicializa vistas, las registra en el escritorio principal y enlaza
 * sus respectivos controladores.</p>
 */
public class App {
    /**
     * Inicia la aplicación Swing.
     *
     * @param args argumentos de línea de comandos (no usados).
     */
    public static void main(String[] args) {
        EmployeeTable employeeTable = new EmployeeTable();
        EmployeeForm employeeForm = new EmployeeForm();
        ProductTable productTable = new ProductTable();
        ProductForm productForm = new ProductForm();
        EmployeeReport employeeReport = new EmployeeReport();
        ProductReport productReport = new ProductReport();
        AboutUsView aboutUsView = new AboutUsView();

        MainView mainView = new MainView();
        mainView.addToDesktopPane(employeeTable.getInternalFrame());
        mainView.addToDesktopPane(employeeForm.getInternalFrame());
        mainView.addToDesktopPane(productTable.getInternalFrame());
        mainView.addToDesktopPane(productForm.getInternalFrame());
        mainView.addToDesktopPane(employeeReport.getInternalFrame());
        mainView.addToDesktopPane(productReport.getInternalFrame());
        mainView.addToDesktopPane(aboutUsView.getInternalFrame());

        EmployeeController employeeController = new EmployeeController(employeeTable, employeeForm, employeeReport);
        ProductController productController = new ProductController(productTable, productForm, productReport);
        MainController controller = new MainController(mainView, employeeController, productController, aboutUsView);
    }
}
