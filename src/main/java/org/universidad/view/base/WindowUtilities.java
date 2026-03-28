package org.universidad.view.base;

import javax.swing.*;

/**
 * Utilidades para la creación de ventanas internas Swing.
 */
public class WindowUtilities {

    /**
     * Crea un {@link JInternalFrame} configurable y ocultable.
     *
     * @param title titulo de la ventana.
     * @param width ancho en pixeles.
     * @param height alto en pixeles.
     * @return ventana interna configurada.
     */
    public static JInternalFrame createInternalFrame(String title, int width, int height) {
        JInternalFrame internalFrame = new JInternalFrame(title, true, true, true, true);
        internalFrame.setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
        internalFrame.setSize(width, height);
        return internalFrame;
    }
}
