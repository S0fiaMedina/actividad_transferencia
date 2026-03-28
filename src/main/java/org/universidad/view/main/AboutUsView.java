package org.universidad.view.main;

import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;

import javax.swing.*;
import java.awt.*;

/**
 * Vista informativa "Sobre nosotros".
 *
 * <p>Muestra la información del autor y de la universidad dentro de una
 * ventana interna con desplazamiento vertical.</p>
 */
public class AboutUsView {

    private JInternalFrame internalFrame;
    private JScrollPane scrollPane;
    private JPanel mainPanel;
    private JPanel authorSection;
    private JPanel universitySection;

    /**
     * Construye la vista y sus secciones informativas.
     */
    public AboutUsView() {
        this.internalFrame = WindowUtilities.createInternalFrame("Sobre Nosotros", 700, 600);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.WHITE);

        buildAuthorSection();
        buildUniversitySection();

        mainPanel.add(authorSection);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(universitySection);

        scrollPane = new JScrollPane(mainPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        this.internalFrame.add(scrollPane);
    }

    private void buildAuthorSection() {
        authorSection = new JPanel();
        authorSection.setLayout(new BoxLayout(authorSection, BoxLayout.Y_AXIS));
        authorSection.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(252, 103, 4), 2),
                "Información del Autor",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                new Color(252, 103, 4)
        ));
        authorSection.setBackground(Color.WHITE);


        JLabel photoLabel = getPhotoLabel();

        JPanel photoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        photoPanel.setBackground(Color.WHITE);
        photoPanel.add(photoLabel);

        authorSection.add(Box.createVerticalStrut(10));
        authorSection.add(photoPanel);
        authorSection.add(Box.createVerticalStrut(10));
        authorSection.add(createInfoLabel("Nombre: Sofia Marcela Medina Díaz"));
        authorSection.add(Box.createVerticalStrut(5));
        authorSection.add(createInfoLabel("Universidad: Compensar"));
        authorSection.add(Box.createVerticalStrut(5));
        authorSection.add(createInfoLabel("Curso: Algoritmos y Programación II"));
        authorSection.add(Box.createVerticalStrut(5));
        authorSection.add(createInfoLabel("Semestre: 2026-I"));
        authorSection.add(Box.createVerticalStrut(10));
    }

    private static JLabel getPhotoLabel() {
        try {
            JLabel photoLabel = new JLabel(ViewUtilities.scaleIcon("images/fotito.jpg", 150, 150), SwingConstants.CENTER);
            photoLabel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
            photoLabel.setPreferredSize(new Dimension(150, 150));
            photoLabel.setMaximumSize(new Dimension(150, 150));
            photoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            photoLabel.setOpaque(true);
            photoLabel.setBackground(Color.WHITE);
            return photoLabel;
        } catch (IllegalArgumentException ex) {
            JLabel photoLabel = new JLabel("[Foto del Estudiante]", SwingConstants.CENTER);
            photoLabel.setFont(new Font("Arial", Font.BOLD, 14));
            photoLabel.setForeground(new Color(141, 141, 141));
            photoLabel.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 2));
            photoLabel.setPreferredSize(new Dimension(150, 150));
            photoLabel.setMaximumSize(new Dimension(150, 150));
            photoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            photoLabel.setOpaque(true);
            photoLabel.setBackground(new Color(240, 240, 240));
            return photoLabel;
        }
    }

    private void buildUniversitySection() {
        universitySection = new JPanel();
        universitySection.setLayout(new BoxLayout(universitySection, BoxLayout.Y_AXIS));
        universitySection.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(64, 120, 200), 2),
                "Información sobre Compensar",
                javax.swing.border.TitledBorder.LEFT,
                javax.swing.border.TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 16),
                new Color(64, 120, 200)
        ));
        universitySection.setBackground(Color.WHITE);

        JLabel desc = getJLabel();

        universitySection.add(Box.createVerticalStrut(10));
        universitySection.add(desc);
        universitySection.add(Box.createVerticalStrut(10));
    }

    private static JLabel getJLabel() {
        JLabel desc = new JLabel("<html><body style='width: 550px; padding: 5px;'>" +
                "Compensar es una Caja de Compensación Familiar que ofrece servicios educativos, " +
                "recreativos y de bienestar a sus afiliados y familias.<br><br>" +
                "Su institución educativa ofrece programas técnicos, tecnológicos y universitarios " +
                "con alta calidad académica, orientados al desarrollo integral de sus estudiantes.<br><br>" +
                "Sede: Bogotá, Colombia<br>" +
                "</body></html>");
        desc.setFont(new Font("Arial", Font.PLAIN, 14));
        desc.setForeground(new Color(55, 65, 81));
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        return desc;
    }

    private JLabel createInfoLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        label.setForeground(new Color(55, 65, 81));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    /**
     * Posiciona el scroll al inicio para mostrar la sección del autor.
     */
    public void showAuthorInfo() {
        SwingUtilities.invokeLater(() -> scrollPane.getVerticalScrollBar().setValue(0));
    }

    /**
     * Desplaza el scroll hacia la sección de información de la universidad.
     */
    public void showUniversityInfo() {
        SwingUtilities.invokeLater(() -> {
            int pos = authorSection.getHeight();
            scrollPane.getVerticalScrollBar().setValue(pos);
        });
    }

    /**
     * Hace visible la ventana interna y la lleva al frente.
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
     * Retorna la ventana interna asociada a esta vista.
     *
     * @return ventana interna de la sección "Sobre nosotros".
     */
    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }
}
