package org.universidad.view.base;

import javax.swing.*;

public class WindowUtilities {


    public static JInternalFrame createInternalFrame(String title, int width, int height) {
        JInternalFrame internalFrame = new JInternalFrame(title, true, true, true, true);
        internalFrame.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        internalFrame.setSize(width, height);
        return internalFrame;
    }
}
