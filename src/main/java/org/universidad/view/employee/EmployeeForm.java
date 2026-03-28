package org.universidad.view.employee;

import org.universidad.model.employee.Employee;
import org.universidad.model.employee.EmployeeShift;
import org.universidad.view.base.FormMode;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa el formulario para crear o actualizar empleados.
 * Permite ingresar y mostrar información relevante del empleado, como nombre, identificación, edad, jornada laboral y años de trabajo.
 * El formulario se adapta según el modo (crear o actualizar) y proporciona métodos para limpiar los campos y establecer datos en el formulario.
 */
public class EmployeeForm extends  JPanel  {

    // Atributos para los componentes del formulario, el modo de operación, los datos del empleado y el marco interno donde se muestra el formulario
    private  JLabel title ;
    private FormMode mode;
    private JButton actionButton;
    private Employee dataForm;
    private JInternalFrame internalFrame;


    private static final String[] EMPLOYEE_SHIFTS = {
            EmployeeShift.MORNING.getValue(),
            EmployeeShift.NIGHT.getValue()
    };


    private JTextField txtNombre;
    private JTextField txtId;
    private JTextField txtEdad;
    private JComboBox<String> cmbJornada;
    private JTextField txtAnios;


    /**
     * Constructor que inicializa el formulario, creando un marco interno y configurando el diseño y los componentes del formulario
     * para registrar o actualizar empleados.
     */
    public EmployeeForm() {
        this.internalFrame = WindowUtilities.createInternalFrame("", 800, 800);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        title = ViewUtilities.createMainTitle("Registrar empleado");
        add(title);
        add(Box.createVerticalStrut(15));
        buildForm();
        add(Box.createVerticalStrut(15));
        buildButtons();

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15)); // margen general

        this.internalFrame.add(this);
    }


    /** Método privado que construye el formulario con los campos necesarios para ingresar la información del empleado,
     * incluyendo nombre, identificación, edad, jornada laboral y años de trabajo.
     * Utiliza un GridLayout para organizar los campos de manera ordenada y clara. */
    private void buildForm() {
        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        txtId = ViewUtilities.createTextField(1);
        txtEdad = ViewUtilities.createTextField(1);
        cmbJornada = ViewUtilities.createSelect(EMPLOYEE_SHIFTS);
        txtAnios = ViewUtilities.createTextField(1);
        txtNombre = ViewUtilities.createTextField(1);

        formPanel.add(ViewUtilities.createLabel("Nombre del empleado:"));
        formPanel.add(txtNombre);

        formPanel.add(ViewUtilities.createLabel("Numero de identificación:"));
        formPanel.add(txtId);

        formPanel.add(ViewUtilities.createLabel("Edad:"));
        formPanel.add(txtEdad);

        formPanel.add(ViewUtilities.createLabel("Jornada en la que trabaja:"));
        formPanel.add(cmbJornada);

        formPanel.add(ViewUtilities.createLabel("Años que lleva trabajando:"));
        formPanel.add(txtAnios);

        add(formPanel);
    }


/**
 * Método privado que construye el panel de botones para el formulario, agregando un botón de acción que se adapta según el modo del formulario (crear o actualizar).
 * El botón se centra en el panel y se le asigna un texto que indica la acción que se realizará al hacer clic en él. */
    private void buildButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        actionButton = ViewUtilities.createButton("Guardar");
        buttonPanel.add(actionButton);
        add(buttonPanel);
    }


    /**
     * Método público que limpia los campos del formulario, restableciendo los valores a sus estados iniciales.
     * Esto incluye vaciar los campos de texto y restablecer la selección del combo box a su valor predeterminado.
     */
    public void clearForm() {
        txtNombre.setText("");
        txtId.setText("");
        txtEdad.setText("");
        txtAnios.setText("");
        cmbJornada.setSelectedIndex(0);
    }


    /**
     * Método público que cambia el modo del formulario entre crear y actualizar, ajustando el texto del botón de acción y el título del marco interno según el nuevo modo.
     * Esto permite que el mismo formulario se utilice para ambas funciones, proporcionando una experiencia de usuario consistente.
     * @param newMode El nuevo modo del formulario, que puede ser FormMode.CREATE o FormMode.UPDATE.
     */
    public void  changeMode(FormMode newMode) {
        this.mode = newMode;
        switch (newMode) {
            case CREATE -> {
                actionButton.setText("Crear");
                this.internalFrame.setTitle("Agregar un empleado");
                this.title.setText("Registrar nuevo empleado");
            }
            case UPDATE -> {
                actionButton.setText("Actualizar");
                this.internalFrame.setTitle("Actualizar información empleado");
                this.title.setText("Actualizar empleado");

            }
        }
    }


    /**
     * Método público que establece los datos de un empleado en el formulario, llenando los campos correspondientes con la información del empleado proporcionado.
     * Esto permite mostrar la información existente de un empleado cuando se está en modo de actualización, facilitando la edición de los datos.
     * @param employee El objeto Employee cuyos datos se mostrarán en el formulario.
     */
    public void setFormData(Employee employee) {
        txtNombre.setText(employee.getName());
        txtId.setText(String.valueOf(employee.getIdentification()));
        txtEdad.setText(String.valueOf(employee.getAge()));
        cmbJornada.setSelectedItem(employee.getShift().getValue());
        txtAnios.setText(String.valueOf(employee.getWorkingTime()));
    }




    /**
     * Método público que hace visible el marco interno que contiene el formulario, asegurándose de que esté seleccionado y al frente de otras ventanas.
     * Si el marco interno está minimizado (iconificado), se restaura para que el usuario pueda interactuar con él.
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
     * Método público que devuelve el marco interno que contiene el formulario,
     * permitiendo acceder a sus propiedades y métodos desde otras partes de la aplicación.
     * @return El JInternalFrame que contiene el formulario de empleado.
     */
    public JInternalFrame getInternalFrame() {
        return this.internalFrame;
    }

    /**
     * Método público que devuelve el botón de acción del formulario,
     * permitiendo agregar listeners o realizar otras configuraciones desde otras partes de la aplicación.
     * @return El JButton que representa el botón de acción (crear o actualizar) en el formulario.
     */
    public JButton getActionButton() {
        return this.actionButton;
    }

    /**
     * Método público que devuelve el modo actual del formulario, indicando si está en modo de creación o actualización.
     * Esto puede ser útil para determinar la lógica a ejecutar al hacer clic en el botón de acción, dependiendo del modo del formulario.
     * @return El FormMode que representa el modo actual del formulario (CREATE o UPDATE).
     */
    public FormMode getMode() {
        return this.mode;
    }

    // Métodos públicos que devuelven los campos de texto y el combo box del formulario, permitiendo acceder a sus valores y configuraciones desde otras partes de la aplicación.
    public JTextField getTxtNombre() {return txtNombre;}
    public JTextField getTxtId() {return txtId;}
    public JTextField getTxtEdad() {return txtEdad;}
    public JComboBox<String> getCmbJornada() {return cmbJornada;}
    public JTextField getTxtAnios() {return txtAnios;}

}
