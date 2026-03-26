package org.universidad;

import org.universidad.controller.EmployeeController;
import org.universidad.controller.MainController;
import org.universidad.view.employee.EmployeeTable;
import org.universidad.view.main.MainView;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        EmployeeTable employeeTable = new EmployeeTable();

        MainView mainView = new MainView();
        mainView.addToDesktopPane(employeeTable.getInternalFrame());

        EmployeeController employeeController = new EmployeeController( employeeTable);
        MainController controller = new MainController(mainView, employeeController);
    }
}
