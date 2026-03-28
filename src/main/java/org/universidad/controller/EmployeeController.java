package org.universidad.controller;

import org.universidad.exception.ValidationException;
import org.universidad.model.employee.Employee;
import org.universidad.model.employee.EmployeeDiscount;
import org.universidad.model.employee.EmployeeShift;
import org.universidad.view.base.FormMode;
import org.universidad.view.base.table.TableAction;
import org.universidad.view.employee.EmployeeForm;
import org.universidad.view.employee.EmployeeReport;
import org.universidad.view.employee.EmployeeTable;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Controlador para gestionar las operaciones relacionadas con los empleados,
 * incluyendo la creación, edición, eliminación y visualización de empleados.
 * Este controlador interactúa con la vista de tabla, formulario y reporte de empleados para mantener la sincronización de datos y proporcionar una experiencia de usuario fluida.
 */
public class EmployeeController {

    // Lista estática para almacenar los datos de los empleados en memoria, junto con un contador para asignar IDs únicos a cada empleado.
    private static List<Employee> employeeData = new ArrayList<>();
    private static int employeeIdCounter = 1;
    private int editingEmployeeId = -1;
    private final EmployeeTable employeeTable;
    private final EmployeeForm employeeForm;
    private final EmployeeReport employeeReport;


    // Constructor que inicializa las vistas de tabla, formulario y reporte de empleados, y configura las acciones para editar y eliminar empleados desde la tabla.
    public EmployeeController(EmployeeTable employeeTable, EmployeeForm employeeForm, EmployeeReport employeeReport) {
        this.employeeTable = employeeTable;
        this.employeeForm = employeeForm;
        this.employeeReport = employeeReport;
        this.addListener();

        /**
         * Configura las acciones para editar y eliminar empleados desde la tabla. Al hacer clic en el botón de editar, se carga la información del empleado seleccionado en el formulario para su edición. Al hacer clic en el botón de eliminar,
         * se muestra una confirmación antes de eliminar al empleado de la lista y actualizar la tabla y el reporte.
         */
        this.employeeTable.setTableAction(new TableAction() {
            @Override
            public void onEdit(int row) {
                if (row >= 0 && row < employeeData.size()) {
                    Employee emp = employeeData.get(row);
                    editingEmployeeId = emp.getId();
                    employeeForm.setFormData(emp);
                    employeeForm.changeMode(FormMode.UPDATE);
                    employeeForm.makeVisible();
                }
            }

            @Override
            public void onDelete(int row) {
                if (row >= 0 && row < employeeData.size()) {
                    Employee emp = employeeData.get(row);
                    int confirm = JOptionPane.showConfirmDialog(
                            employeeTable.getInternalFrame(),
                            "¿Está seguro de eliminar al empleado " + emp.getName() + "?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION
                    );
                    if (confirm == JOptionPane.YES_OPTION) {
                        deleteEmployee(emp.getId());
                    }
                }
            }
        });
    }

    /**
     * Gestiona las opciones del menú relacionadas con los empleados. Dependiendo de la opción seleccionada,
     * muestra la tabla de empleados actuales,
     * el formulario para registrar un nuevo empleado o el reporte de empleados.
     * @param option La opción del menú seleccionada por el usuario,
     *               que puede ser "Gestionar empleados actuales", "Registrar nuevo empleado" o "Ver reporte de empleados".
     */
    public void manageEmployeeMenu(String option) {
        switch (option) {
            case "Gestionar empleados actuales":
                this.employeeTable.makeVisible();
                break;
            case "Registrar nuevo empleado":
                this.employeeForm.changeMode(FormMode.CREATE);
                this.employeeForm.makeVisible();
                break;
            case "Ver reporte de empleados":
                this.employeeReport.makeVisible();
                break;
        }
    }

    /**
     * Agrega un ActionListener al botón de acción del formulario de empleados para manejar la creación y edición de empleados.
     * Al hacer clic en el botón, se valida la información ingresada en el formulario y,
     * dependiendo del modo del formulario (crear o editar), se llama al método correspondiente para crear o actualizar el empleado.
     */
    private void addListener() {
        this.employeeForm.getActionButton().addActionListener(e -> {
            try {
                Employee employee = this.validateEmployeeData();
                if (this.employeeForm.getMode() == FormMode.CREATE) {
                    this.createEmployee(employee);
                } else {
                    this.editEmployee(employee);
                }
            } catch (ValidationException ex) {
                JOptionPane.showMessageDialog(employeeForm.getInternalFrame(), ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
            } catch (NullPointerException ex) {
                JOptionPane.showMessageDialog(employeeForm.getInternalFrame(), "Los campos están incompletos.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Valida la información ingresada en el formulario de empleados. Verifica que los campos de nombre, identificación, edad, jornada y años de trabajo sean válidos y estén completos.
     * Si la validación es exitosa, crea un nuevo objeto Employee con los datos ingresados y lo devuelve. Si la validación falla, lanza una ValidationException con un mensaje de error específico para el campo que no cumple con los requisitos.
     * @return Un objeto Employee con los datos validados del formulario.
     * @throws ValidationException Si alguno de los campos del formulario no cumple con los requisitos de validación, se lanza esta excepción con un mensaje de error específico.
     */
    private Employee validateEmployeeData() throws ValidationException {
        Employee newEmployee = new Employee();
        newEmployee.setName(ControllerUtilities.validateString(this.employeeForm.getTxtNombre().getText(), "Nombre"));
        newEmployee.setIdentification(ControllerUtilities.validateLong(this.employeeForm.getTxtId().getText(), "Identificación"));
        newEmployee.setAge(ControllerUtilities.validateInt(this.employeeForm.getTxtEdad().getText(), "Edad"));
        newEmployee.setShift(EmployeeShift.fromValue(Objects.requireNonNull(this.employeeForm.getCmbJornada().getSelectedItem()).toString()));
        newEmployee.setWorkingTime(ControllerUtilities.validateInt(this.employeeForm.getTxtAnios().getText(), "Años de trabajo"));
        return newEmployee;
    }

    /**
     * Crea un nuevo empleado con la información proporcionada en el formulario.
     * Asigna un ID único al nuevo empleado, calcula su descuento basado en los años de trabajo, y lo agrega a la lista de empleados.
     * Luego, actualiza la tabla y el reporte de empleados para reflejar el nuevo empleado, muestra un mensaje de éxito, y cierra el formulario.
     * @param newEmployee El objeto Employee que contiene la información del nuevo empleado a crear, que ha sido validada previamente.
     */
    private void createEmployee(Employee newEmployee) {
        newEmployee.setId(employeeIdCounter);
        newEmployee.setEmployeeDiscount(this.calculateDiscount(newEmployee.getWorkingTime()));
        employeeData.add(newEmployee);
        employeeIdCounter++;

        JOptionPane.showMessageDialog(employeeForm.getInternalFrame(), "Empleado creado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        this.employeeTable.updateEmployeeData(employeeData);
        this.employeeReport.updateData(employeeData);
        this.employeeForm.clearForm();
        this.employeeForm.getInternalFrame().setVisible(false);
        this.employeeTable.makeVisible();
    }

    /**
     * Calcula el descuento para un empleado basado en sus años de trabajo.
     * Si el empleado tiene menos de 1 año de trabajo, recibe un descuento del 15% en productos y 20% en servicios.
     * Si tiene entre 1 y 5 años de trabajo, recibe un descuento del 30% en ambos productos y servicios.
     * Si tiene más de 5 años de trabajo, recibe un descuento del 50% en productos y 60% en servicios.
     * @param workingTime El número de años de trabajo del empleado, que se utiliza para determinar el nivel de descuento que recibirá.
     * @return Un objeto EmployeeDiscount que contiene los porcentajes de descuento para productos y servicios basados en los años de trabajo del empleado.
     */
    private EmployeeDiscount calculateDiscount(int workingTime) {
        if (workingTime < 1) return new EmployeeDiscount(0.15, 0.20);
        else if (workingTime <= 5) return new EmployeeDiscount(0.30, 0.30);
        else return new EmployeeDiscount(0.50, 0.60);
    }

    /**
     * Edita la información de un empleado existente con los datos proporcionados en el formulario.
     * Busca el empleado en la lista de empleados utilizando su ID, actualiza su información con los nuevos datos, y recalcula su descuento basado en los años de trabajo.
     * Luego, actualiza la tabla y el reporte de empleados para reflejar los cambios, muestra un mensaje de éxito, y cierra el formulario.
     * @param employeeUpdate El objeto Employee que contiene la información actualizada del empleado a editar, que ha sido validada previamente.
     */
    private void editEmployee(Employee employeeUpdate) {
        for (int i = 0; i < employeeData.size(); i++) {
            if (employeeData.get(i).getId() == editingEmployeeId) {
                employeeUpdate.setId(editingEmployeeId);
                employeeUpdate.setEmployeeDiscount(this.calculateDiscount(employeeUpdate.getWorkingTime()));
                employeeData.set(i, employeeUpdate);
                break;
            }
        }
        editingEmployeeId = -1;
        this.employeeTable.updateEmployeeData(employeeData);
        this.employeeReport.updateData(employeeData);

        JOptionPane.showMessageDialog(employeeForm.getInternalFrame(), "Empleado actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        this.employeeForm.getInternalFrame().setVisible(false);
        this.employeeTable.makeVisible();
    }

    /**
     * Elimina un empleado de la lista de empleados utilizando su ID.
     * Busca el empleado en la lista y lo elimina, luego actualiza la tabla y el reporte de empleados para reflejar la eliminación, y muestra un mensaje de éxito.
     * @param employeeId El ID del empleado que se desea eliminar de la lista de empleados.
     */
    private void deleteEmployee(int employeeId) {
        employeeData.removeIf(employee -> employee.getId() == employeeId);
        this.employeeTable.updateEmployeeData(employeeData);
        this.employeeReport.updateData(employeeData);

        JOptionPane.showMessageDialog(employeeTable.getInternalFrame(), "Empleado eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}
