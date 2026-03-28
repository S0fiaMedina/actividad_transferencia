package org.universidad.controller;

import org.universidad.exception.ValidationException;
import org.universidad.model.product.Product;
import org.universidad.model.product.ProductTypeEnum;
import org.universidad.view.base.FormMode;
import org.universidad.view.base.table.TableAction;
import org.universidad.view.product.ProductForm;
import org.universidad.view.product.ProductReport;
import org.universidad.view.product.ProductTable;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Controlador para gestionar las operaciones relacionadas con los productos, incluyendo la creación, edición, eliminación y visualización de productos.
 * Este controlador interactúa con la vista (ProductTable, ProductForm, ProductReport) y el modelo (Product) para mantener la lógica de negocio separada de la presentación.
 */
public class ProductController {

    private static List<Product> productData = new ArrayList<>();
    private static int productIdCounter = 1;
    private int editingProductId = -1;
    private final ProductTable productTable;
    private final ProductForm productForm;
    private final ProductReport productReport;

    /**
     * Constructor que inicializa el controlador con las vistas necesarias para gestionar los productos, y configura los listeners para las acciones de la tabla.
     * @param productTable La vista de tabla que muestra la lista de productos y permite editar o eliminar productos existentes
     * @param productForm La vista de formulario que permite crear o editar un producto, con campos para el nombre, tipo, cantidad, valor unitario, etc.
     * @param productReport La vista de reporte que muestra un resumen de los productos registrados, incluyendo el total de productos, el valor total del inventario, etc.
     */
    public ProductController(ProductTable productTable, ProductForm productForm, ProductReport productReport) {
        this.productTable = productTable;
        this.productForm = productForm;
        this.productReport = productReport;
        this.addListener();
        this.productTable.setTableAction(new TableAction() {
            @Override
            public void onEdit(int row) {
                if (row >= 0 && row < productData.size()) {
                    Product p = productData.get(row);
                    editingProductId = p.getId();
                    productForm.setFormData(p);
                    productForm.changeMode(FormMode.UPDATE);
                    productForm.makeVisible();
                }
            }

            @Override
            public void onDelete(int row) {
                if (row >= 0 && row < productData.size()) {
                    Product p = productData.get(row);
                    int confirm = JOptionPane.showConfirmDialog(
                            productTable.getInternalFrame(),
                            "¿Está seguro de eliminar el producto " + p.getName() + "?",
                            "Confirmar eliminación",
                            JOptionPane.YES_NO_OPTION
                    );
                    if (confirm == JOptionPane.YES_OPTION) {
                        deleteProduct(p.getId());
                    }
                }
            }
        });
    }

    /**
     * Maneja las acciones del menú relacionadas con los productos, redirigiendo a la vista correspondiente según la opción seleccionada por el usuario.
     * @param option La opción seleccionada por el usuario en el menú, que puede ser "Gestionar productos actuales", "Registrar nuevo producto" o "Ver reporte de productos"
     */
    public void manageProductMenu(String option) {
        switch (option) {
            case "Gestionar productos actuales":
                this.productTable.makeVisible();
                break;
            case "Registrar nuevo producto":
                this.productForm.changeMode(FormMode.CREATE);
                this.productForm.makeVisible();
                break;
            case "Ver reporte de productos":
                this.productReport.makeVisible();
                break;
        }
    }

    /**
     * Agrega un listener al botón de acción del formulario de producto,
     * que maneja tanto la creación como la edición de productos según el modo actual del formulario. +
     * El listener valida los datos ingresados por el usuario, crea o actualiza el producto en la lista de productos, y actualiza las vistas correspondientes (tabla y reporte) para reflejar los cambios.
     */
    private void addListener() {
        this.productForm.getActionButton().addActionListener(e -> {
            try {
                Product product = this.validateProductData();
                if (this.productForm.getMode() == FormMode.CREATE) {
                    this.createProduct(product);
                } else {
                    this.editProduct(product);
                }
            } catch (ValidationException ex) {
                JOptionPane.showMessageDialog(productForm.getInternalFrame(), ex.getMessage(), "Error de validación", JOptionPane.ERROR_MESSAGE);
            } catch (NullPointerException ex) {
                JOptionPane.showMessageDialog(productForm.getInternalFrame(), "Los campos están incompletos.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * Valida los datos ingresados en el formulario de producto, asegurándose de que el nombre no esté vacío, el tipo de producto sea válido, la cantidad sea un número entero positivo, y el valor unitario sea un número decimal positivo.
     * Si los datos son válidos, crea un objeto Product con los valores ingresados, calcula el IVA basado en el tipo de producto, y calcula el precio total basado en la cantidad, el valor unitario y el IVA.
     * @return Un objeto Product con los datos validados del formulario, incluyendo el cálculo del IVA y el precio total basado en la cantidad y el valor unitario.
     * @throws ValidationException Si alguno de los campos no cumple con las validaciones establecidas (por ejemplo, si el nombre está vacío, la cantidad no es un número entero positivo, o el valor unitario no es un número decimal positivo), se lanza una excepción de validación con un mensaje descriptivo del error.
     */
    private Product validateProductData() throws ValidationException {
        Product p = new Product();
        p.setName(ControllerUtilities.validateString(this.productForm.getTxtNombre().getText(), "Nombre"));
        String tipoStr = Objects.requireNonNull(this.productForm.getCmbTipo().getSelectedItem()).toString();
        p.setProductType(ProductTypeEnum.fromDisplayName(tipoStr));
        p.setQuantity(ControllerUtilities.validateInt(this.productForm.getTxtUnidades().getText(), "Unidades"));
        p.setUnitPrice(ControllerUtilities.validateDouble(this.productForm.getTxtValorUnitario().getText(), "Valor Unitario"));
        double iva = p.getUnitPrice() * p.getProductType().getTaxDiscount();
        p.setIvaValue(iva);
        p.setTotalPrice(p.getQuantity() * p.getUnitPrice() + iva);
        return p;
    }

    /**
     * Crea un nuevo producto agregándolo a la lista de productos, asignándole un ID único basado en un contador,
     * y actualizando las vistas correspondientes (tabla y reporte) para reflejar el nuevo producto registrado.
     * @param newProduct El objeto Product que contiene los datos del nuevo producto a crear, incluyendo el nombre, tipo, cantidad, valor unitario, IVA y precio total calculados previamente en la validación de datos.
     */
    private void createProduct(Product newProduct) {
        newProduct.setId(productIdCounter);
        productData.add(newProduct);
        productIdCounter++;

        JOptionPane.showMessageDialog(productForm.getInternalFrame(), "Producto creado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        this.productTable.updateProductData(productData);
        this.productReport.updateData(productData);
        this.productForm.clearForm();
        this.productForm.getInternalFrame().setVisible(false);
        this.productTable.makeVisible();
    }

    /**
     * Edita un producto existente en la lista de productos, buscando el producto por su ID (almacenado en editingProductId),
     * actualizando sus datos con los valores del producto actualizado proporcionado como parámetro, y luego actualizando las vistas correspondientes (tabla y reporte) para reflejar los cambios realizados en el producto editado.
     * @param productUpdate El objeto Product que contiene los datos actualizados del producto a editar,
     *                      incluyendo el nombre, tipo, cantidad, valor unitario, IVA y precio total calculados previamente en la validación de datos. El ID del producto a editar se mantiene igual al ID original del producto que se está editando (almacenado en editingProductId) para asegurar que se actualice el producto correcto en la lista de productos.
     */
    private void editProduct(Product productUpdate) {
        for (int i = 0; i < productData.size(); i++) {
            if (productData.get(i).getId() == editingProductId) {
                productUpdate.setId(editingProductId);
                productData.set(i, productUpdate);
                break;
            }
        }
        editingProductId = -1;
        this.productTable.updateProductData(productData);
        this.productReport.updateData(productData);

        JOptionPane.showMessageDialog(productForm.getInternalFrame(), "Producto actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        this.productForm.getInternalFrame().setVisible(false);
        this.productTable.makeVisible();
    }

    /**
     * Elimina un producto de la lista de productos buscando el producto por su ID proporcionado como parámetro,
     * y luego actualiza las vistas correspondientes (tabla y reporte) para reflejar la eliminación del producto.
     * El método muestra un mensaje de confirmación antes de eliminar el producto, y un mensaje
     * @param productId El ID del producto a eliminar, que se utiliza para identificar el producto correcto en la lista de productos y eliminarlo. El método utiliza una expresión lambda para filtrar la lista de productos y eliminar el producto con el ID coincidente, y luego actualiza las vistas para reflejar la eliminación del producto. Si la eliminación es exitosa, se muestra un mensaje de confirmación al usuario.
     */
    private void deleteProduct(int productId) {
        productData.removeIf(p -> p.getId() == productId);
        this.productTable.updateProductData(productData);
        this.productReport.updateData(productData);

        JOptionPane.showMessageDialog(productTable.getInternalFrame(), "Producto eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}
