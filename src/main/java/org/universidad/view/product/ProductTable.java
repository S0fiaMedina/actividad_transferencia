package org.universidad.view.product;

import org.universidad.model.product.Product;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;
import org.universidad.view.base.table.GenericTable;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Vista tabular para la gestion de productos.
 *
 * <p>Extiende {@link GenericTable} para mostrar el listado de productos con
 * informacion de tipo, unidades y valores monetarios calculados.</p>
 */
public class ProductTable extends GenericTable {

    private JInternalFrame internalFrame;
    private JPanel panel;

    /**
     * Construye la tabla de productos e inicializa su contenedor visual.
     */
    public ProductTable() {
        super(new String[]{
                "Nombre",
                "Tipo",
                "Unidades",
                "Valor Unitario",
                "Valor IVA",
                "Valor Total"
        }, new Object[][]{});
        this.init();
    }

    private void init() {
        this.internalFrame = WindowUtilities.createInternalFrame("Productos actuales", 900, 600);
        this.panel = new JPanel(new BorderLayout(10, 10));
        this.panel.add(ViewUtilities.createMainTitle("Productos actuales"), BorderLayout.NORTH);
        this.panel.add(scrollPane, BorderLayout.CENTER);
        this.internalFrame.add(panel);
    }

    /**
     * Retorna la ventana interna que contiene la tabla de productos.
     *
     * @return ventana interna de productos.
     */
    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }

    /**
     * Hace visible la ventana interna de productos y la lleva al frente.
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
     * Actualiza los datos mostrados en la tabla a partir de la lista recibida.
     *
     * @param products lista de productos a renderizar en la tabla.
     */
    public void updateProductData(List<Product> products) {
        Object[][] data = new Object[products.size()][6];
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            data[i][0] = p.getName();
            data[i][1] = p.getProductType() != null ? p.getProductType().getDisplayName() : "";
            data[i][2] = p.getQuantity();
            data[i][3] = String.format("$%.2f", p.getUnitPrice());
            data[i][4] = String.format("$%.2f", p.getIvaValue());
            data[i][5] = String.format("$%.2f", p.getTotalPrice());
        }
        this.updateData(data);
    }
}
