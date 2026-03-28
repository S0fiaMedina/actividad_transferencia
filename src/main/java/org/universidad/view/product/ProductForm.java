package org.universidad.view.product;

import org.universidad.model.product.Product;
import org.universidad.model.product.ProductTypeEnum;
import org.universidad.view.base.FormMode;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa el formulario para crear o actualizar productos.
 * Permite ingresar y mostrar información relevante del producto, como nombre, tipo, cantidad y valor unitario.
 * El formulario se adapta según el modo (crear o actualizar) y proporciona métodos para limpiar los campos y establecer datos en el formulario.
 */
public class ProductForm extends JPanel {

    private JLabel title;
    private FormMode mode;
    private JButton actionButton;
    private JInternalFrame internalFrame;

    private JTextField txtNombre;
    private JComboBox<String> cmbTipo;
    private JTextField txtUnidades;
    private JTextField txtValorUnitario;

    private static final String[] PRODUCT_TYPES;
    static {
        ProductTypeEnum[] values = ProductTypeEnum.values();
        PRODUCT_TYPES = new String[values.length];
        for (int i = 0; i < values.length; i++) {
            PRODUCT_TYPES[i] = values[i].getDisplayName();
        }
    }

    // Constructor que inicializa el formulario, creando un marco interno y configurando el diseño y los componentes del formulario para registrar o actualizar productos.
    public ProductForm() {
        this.internalFrame = WindowUtilities.createInternalFrame("", 800, 500);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        title = ViewUtilities.createMainTitle("Registrar producto");
        add(title);
        add(Box.createVerticalStrut(15));
        buildForm();
        add(Box.createVerticalStrut(15));
        buildButtons();
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        this.internalFrame.add(this);
    }

    /**
     * Construye el formulario con los campos necesarios para ingresar la información del producto, incluyendo el nombre, tipo, cantidad y valor unitario.
     * Los campos se organizan en un panel con un diseño de cuadrícula para una presentación clara y ordenada de la información del producto.
     */
    private void buildForm() {
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        txtNombre = ViewUtilities.createTextField(1);
        cmbTipo = ViewUtilities.createSelect(PRODUCT_TYPES);
        txtUnidades = ViewUtilities.createTextField(1);
        txtValorUnitario = ViewUtilities.createTextField(1);

        formPanel.add(ViewUtilities.createLabel("Nombre del producto:"));
        formPanel.add(txtNombre);

        formPanel.add(ViewUtilities.createLabel("Tipo de producto:"));
        formPanel.add(cmbTipo);

        formPanel.add(ViewUtilities.createLabel("Unidades:"));
        formPanel.add(txtUnidades);

        formPanel.add(ViewUtilities.createLabel("Valor unitario:"));
        formPanel.add(txtValorUnitario);

        add(formPanel);
    }

    /**
     * Construye el panel de botones para el formulario, agregando un botón de acción que se utilizará para guardar o actualizar la información del producto según el modo del formulario (crear o actualizar).
     * El botón se centra en el panel y se le asigna un texto que se adapta al modo actual del formulario para proporcionar una experiencia de usuario clara y coherente.
     */
    private void buildButtons() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        actionButton = ViewUtilities.createButton("Guardar");
        buttonPanel.add(actionButton);
        add(buttonPanel);
    }

    /**
     * Limpia los campos del formulario, restableciendo el texto de los campos de entrada a vacío y seleccionando la primera opción en el combo box de tipo de producto.
     */
    public void clearForm() {
        txtNombre.setText("");
        txtUnidades.setText("");
        txtValorUnitario.setText("");
        cmbTipo.setSelectedIndex(0);
    }

    /**
     * Cambia el modo del formulario entre crear y actualizar, actualizando el texto del botón de acción, el título del marco interno y el título del formulario para reflejar la acción que se realizará al guardar la información del producto.
     * @param newMode El nuevo modo del formulario, que puede ser FormMode.CREATE para crear un nuevo producto o FormMode.UPDATE para actualizar un producto existente.
     */
    public void changeMode(FormMode newMode) {
        this.mode = newMode;
        switch (newMode) {
            case CREATE -> {
                actionButton.setText("Crear");
                this.internalFrame.setTitle("Agregar un producto");
                this.title.setText("Registrar nuevo producto");
            }
            case UPDATE -> {
                actionButton.setText("Actualizar");
                this.internalFrame.setTitle("Actualizar información producto");
                this.title.setText("Actualizar producto");
            }
        }
    }

    /**
     * Establece los datos del producto en los campos del formulario, llenando el nombre, tipo, cantidad y valor unitario según la información proporcionada por el objeto Product.
     * Esto permite que el formulario muestre la información actual del producto cuando se está en modo de actualización, facilitando la edición de los datos existentes.
     * @param product El objeto Product que contiene la información del producto que se desea mostrar en el formulario.
     */
    public void setFormData(Product product) {
        txtNombre.setText(product.getName());
        txtUnidades.setText(String.valueOf(product.getQuantity()));
        txtValorUnitario.setText(String.valueOf(product.getUnitPrice()));
        if (product.getProductType() != null) {
            cmbTipo.setSelectedItem(product.getProductType().getDisplayName());
        }
    }

    /**
     * Hace visible el marco interno que contiene el formulario, asegurándose de que esté seleccionado y al frente de otras ventanas internas, y desiconizándolo si está minimizado.
     * Esto permite que el formulario se muestre correctamente cuando se llama a este método, proporcionando una experiencia de usuario fluida al interactuar con el formulario para crear o actualizar productos.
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

    // Getters para acceder a los componentes del formulario desde otras partes de la aplicación, permitiendo interactuar con el marco interno, el botón de acción, el modo del formulario y los campos de entrada para el nombre, tipo, cantidad y valor unitario del producto.
    public JInternalFrame getInternalFrame() { return this.internalFrame; }
    public JButton getActionButton() { return this.actionButton; }
    public FormMode getMode() { return this.mode; }
    public JTextField getTxtNombre() { return txtNombre; }
    public JComboBox<String> getCmbTipo() { return cmbTipo; }
    public JTextField getTxtUnidades() { return txtUnidades; }
    public JTextField getTxtValorUnitario() { return txtValorUnitario; }
}
