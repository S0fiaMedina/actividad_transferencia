package org.universidad.view.base;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

public class ViewUtilities {


    /**
     * Crea un JLabel con un estilo específico para el título principal.
     *
     * @param title El texto del título a mostrar.
     * @return Un JLabel estilizado para el título principal.
     */
    public static JLabel createMainTitle(String title) {
        Font orangeFont = new Font("Arial", Font.BOLD, 32);
        JLabel mainTitle = new JLabel(title, SwingConstants.CENTER);
        mainTitle.setFont(orangeFont);
        mainTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainTitle.setForeground(new Color(252, 103, 4));
        return mainTitle;
    }



    /**
     * Crea un JLabel con un estilo específico para el subtítulo.
     *
     * @param title El texto del subtítulo a mostrar.
     * @return Un JLabel estilizado para el subtítulo.
     */
    public static JLabel createSubTitle(String title) {
        Font blueFont = new Font("Arial", Font.PLAIN, 24);
            JLabel subTitle = new JLabel(title, SwingConstants.LEFT);
        subTitle.setFont(blueFont);
        subTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        subTitle.setForeground(new Color(86, 86, 86));
        return subTitle;
    }




    /**
     * Crea un JLabel con un estilo específico para el texto común.
     *
     * @param text El texto a mostrar.
     * @return Un JLabel estilizado para el texto común.
     */
    public static JLabel createCommonText(String text, Color color) {
        Font commonFont = new Font("Arial", Font.PLAIN, 18);
        JLabel commonText = new JLabel(text, SwingConstants.LEFT);
        commonText.setFont(commonFont);
        commonText.setForeground(color);
        return commonText;
    }



    public static ImageIcon createImageIcon(String path) {
        java.net.URL imgURL = ViewUtilities.class
                .getClassLoader()
                .getResource(path);

        if (imgURL != null) {
            return new ImageIcon(imgURL);
        } else {
            System.err.println("Couldn't find file: " + path);
            throw new IllegalArgumentException("No se pudo cargar la imagen: " + path);
        }
    }


    public static ImageIcon scaleIcon(String path , int w, int h) {
        ImageIcon icon = createImageIcon(path);
        Image img = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(img);
    }




    public static  JMenu createMenu( String title, String[][] itemsData ) {
        ImageIcon icon = ViewUtilities.scaleIcon("images/menu-logo.png", 20, 20);

        JMenu menu = new JMenu(title);
        menu.setForeground(Color.WHITE);

        for (String[] item : itemsData) {
            JMenuItem menuItem = new JMenuItem(item[0], icon);
            menuItem.setOpaque(true);
            menuItem.setBackground(Color.WHITE);
            menu.add(menuItem);
        }

        return menu;
    }


    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 18));
        label.setForeground(new Color(141, 141, 141));
        return label;
    }


    public static JComboBox<String> createSelect(String[] options) {
        JComboBox<String> combo = new JComboBox<>(options);

        // Fuente
        combo.setFont(new Font("SansSerif", Font.PLAIN, 14));

        // Colores
        combo.setBackground(Color.WHITE);
        combo.setForeground(new Color(55, 65, 81));

        // Borde + padding
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(156, 163, 175), 1),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));

        // Tamaño
        combo.setPreferredSize(new Dimension(220, 32));

        return combo;
    }


    public static JTextField createTextField(int columns) {

        JTextField textField = new JTextField(columns);
        textField.setFont(new Font("Arial", Font.PLAIN, 18));
        textField.setBackground(Color.WHITE);
        textField.setForeground(new Color(55, 65, 81));

        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(156, 163, 175), 1),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
        textField.setPreferredSize(new Dimension(220, 22));
        return  textField;
    }

    public static JButton createButton(String text) {
        JButton btn = new JButton(text);

        // Colores base
        Color background = new Color(250, 100, 0); // #fa6400
        Color textColor = Color.WHITE;

        // Estilo
        btn.setBackground(background);
        btn.setForeground(textColor);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Fuente (similar a system-ui)
        btn.setFont(new Font("SansSerif", Font.BOLD, 16));

        // Padding (aproximación)
        btn.setBorder(new CompoundBorder(
                new LineBorder(new Color(250, 100, 0)),
                new EmptyBorder(12, 20, 12, 20)
        ));
        btn.setBorder(new EmptyBorder(12, 20, 12, 20));
        btn.setContentAreaFilled(false);
        btn.setOpaque(true);

        return btn;
    }



}
