package org.universidad.view.main;

import org.universidad.view.base.ViewUtilities;

import javax.swing.*;

import java.awt.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

/**
 * Vista principal de la aplicación.
 *
 * <p>Contiene el encabezado, el menú principal y el escritorio donde se
 * agregan las ventanas internas de cada módulo.</p>
 */
public class MainView {

    private JFrame frame;
    private JDesktopPane desktopPane;
    private JMenuBar mainMenu;


    /**
     * Construye y muestra la ventana principal.
     */
    public MainView() {
        // crear frame
        frame = new JFrame("Ventana principal ");
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);

        this.createDesktopPane();

        frame.setVisible(true);
    }

    /**
     * Crea y configura el {@link JDesktopPane} principal.
     */
    public void createDesktopPane() {
        desktopPane = new JDesktopPane();
        desktopPane.setSize(800, 800);
        desktopPane.setVisible(true);
        desktopPane.setLayout(new BorderLayout(10, 10));
        desktopPane.setSize(800, 800);
        this.buildMainPanelContent();
        frame.add(desktopPane);
    }


    private void buildMainPanelContent() {
        desktopPane.add(this.createHeader(), BorderLayout.NORTH);
        desktopPane.add(this.createContentPanel(), BorderLayout.CENTER);


    }


    private JMenuBar createMenu() {


        mainMenu = new JMenuBar();
        JMenu employeeMenu = ViewUtilities.createMenu("Empleados", new String[][]{
                {"Gestionar empleados actuales"},
                {"Registrar nuevo empleado"},
                {"Ver reporte de empleados"}
        });
        JMenu productMenu = ViewUtilities.createMenu("Productos", new String[][]{
                {"Gestionar productos actuales"},
                {"Registrar nuevo producto"},
                {"Ver reporte de productos"}
        });

        JMenu aboutUsMenu = ViewUtilities.createMenu("Sobre nosotros", new String[][]{
                {"Informacion del autor"},
                {"Informacion de la  universidad"}
        });
        mainMenu.setOpaque(false);

        mainMenu.add(employeeMenu);
        mainMenu.add(productMenu);
        mainMenu.add(aboutUsMenu);

        return mainMenu;
    }


    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel logoLabel = new JLabel(ViewUtilities.createImageIcon("images/complete-logo.png"));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        header.add(Box.createVerticalStrut(30));
        JLabel titleLabel = ViewUtilities.createMainTitle("Bienvenido a la tienda de la universidad");

        JMenuBar menu = this.createMenu();
        JPanel menuContainer = new JPanel(new FlowLayout(FlowLayout.LEFT));
        menuContainer.setBackground(new Color(252, 103, 4));
        menuContainer.add(menu);

        header.add(menuContainer);
        header.add(logoLabel);
        header.add(titleLabel);
        header.setBackground(Color.WHITE);
        return header;
    }


    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new FlowLayout(FlowLayout.LEFT,  10, 10));
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(ViewUtilities.createSubTitle("Sistema de Gestión de Tienda Compensar"), BorderLayout.NORTH);
        contentPanel.add(ViewUtilities.createCommonText("<html>" +
                "Este sistema permite gestionar los productos y empleados de la tienda de la universidad,<br>" +
                "así como generar reportes detallados sobre el desempeño de la tienda.<br>" +
                "Por favor selecione una opción del menú para comenzar a utilizar el sistema."
                + "</html>", Color.BLACK));
        return contentPanel;
    }


    /**
     * Agrega una ventana interna al escritorio principal.
     *
     * @param internalFrame ventana interna a registrar.
     */
    public void addToDesktopPane(JInternalFrame internalFrame) {
        desktopPane.add(internalFrame);
        desktopPane.revalidate();
        desktopPane.repaint();
    }


    /**
     * Retorna la barra de menú principal para registrar listeners.
     *
     * @return barra de menú principal.
     */
    public JMenuBar getMainMenu() {
        return mainMenu;
    }



}
