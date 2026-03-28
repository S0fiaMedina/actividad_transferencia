package org.universidad.view.employee;

import org.universidad.model.employee.Employee;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Clase que representa un reporte visual de empleados por jornada laboral utilizando un gráfico de pastel.
 * Permite mostrar la distribución de empleados en diferentes jornadas (diurno y nocturno) y actualizar los datos del gráfico según la lista de empleados proporcionada.
 * El reporte se muestra en un marco interno dentro de la aplicación, con un diseño limpio y fácil de entender para el usuario.
 */
public class EmployeeReport {

    private JInternalFrame internalFrame;
    private PieChartPanel chartPanel;

    /**
     * Constructor que inicializa el reporte de empleados, creando un marco interno y configurando el diseño del panel principal que contiene el título y el gráfico de pastel para mostrar la distribución de empleados por jornada laboral.
     */
    public EmployeeReport() {
        this.internalFrame = WindowUtilities.createInternalFrame("Reporte de Empleados", 700, 500);
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(ViewUtilities.createMainTitle("Reporte de Empleados por Jornada"), BorderLayout.NORTH);
        chartPanel = new PieChartPanel();
        mainPanel.add(chartPanel, BorderLayout.CENTER);
        this.internalFrame.add(mainPanel);
    }

    /**
     * Actualiza los datos del gráfico de pastel según la lista de empleados proporcionada, contando cuántos empleados pertenecen a cada jornada laboral (diurno y nocturno) y actualizando el gráfico con esta información.
     * @param employees La lista de empleados que se utilizará para calcular la distribución por jornada laboral y actualizar el gráfico de pastel.
     */
    public void updateData(List<Employee> employees) {
        Map<String, Integer> data = new LinkedHashMap<>();
        data.put("DIURNO", 0);
        data.put("NOCTURNO", 0);
        for (Employee e : employees) {
            if (e.getShift() != null) {
                String key = e.getShift().getValue();
                data.put(key, data.getOrDefault(key, 0) + 1);
            }
        }
        chartPanel.setData(data);
    }

    /**
     * Hace visible el marco interno que contiene el reporte de empleados, asegurándose de que esté seleccionado y al frente de otras ventanas internas, y desiconizándolo si está minimizado.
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
     * Devuelve el marco interno que contiene el reporte de empleados, permitiendo acceder a sus propiedades y métodos desde otras partes de la aplicación.
     * @return El JInternalFrame que contiene el reporte de empleados por jornada laboral.
     */
    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }

    /**
     * Clase interna que extiende JPanel para representar un gráfico de pastel que muestra la distribución de empleados por jornada laboral.
     * El panel se encarga de dibujar el gráfico de pastel y la leyenda correspondiente, utilizando colores personalizados para cada categoría y mostrando un mensaje cuando no hay datos disponibles.
     */
    static class PieChartPanel extends JPanel {
        private Map<String, Integer> data = new LinkedHashMap<>();
        private final Color[] colors = {
            new Color(252, 103, 4),
            new Color(64, 120, 200),
            new Color(80, 180, 80),
            new Color(200, 60, 60),
            new Color(180, 180, 60)
        };

        /** Método público que establece los datos del gráfico de pastel, actualizando la información que se mostrará en el gráfico y repintando el panel para reflejar los cambios.
         * @param data Un mapa que contiene las categorías (por ejemplo, "DIURNO" y "NOCTURNO") como claves y el número de empleados en cada categoría como valores.
         */
        public void setData(Map<String, Integer> data) {
            this.data = data;
            repaint();
        }

        /**
         * Método protegido que se llama para pintar el componente, dibujando el gráfico de pastel basado en los datos proporcionados, mostrando un mensaje cuando no hay datos disponibles y dibujando la leyenda correspondiente para cada categoría.
         * @param g El objeto Graphics que se utiliza para dibujar el componente, que se convierte a Graphics2D para habilitar el antialiasing y mejorar la calidad del dibujo del gráfico de pastel.
         */
        @Override
        protected void paintComponent(Graphics g) {

            // aqui se dibuja el grafico de pastel, se calcula el total de empleados para determinar el ángulo de cada sección del pastel, y se dibujan las secciones y la leyenda correspondiente para cada categoría (diurno y nocturno).
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int total = data.values().stream().mapToInt(Integer::intValue).sum();
            if (total == 0) {
                g2.setFont(new Font("Arial", Font.PLAIN, 16));
                g2.setColor(Color.GRAY);
                g2.drawString("Sin datos para mostrar", 100, getHeight() / 2);
                return;
            }
            int x = 50, y = 50, w = 300, h = 300;
            double startAngle = 0;
            int colorIdx = 0;
            int legendY = 80;
            for (Map.Entry<String, Integer> entry : data.entrySet()) {
                if (entry.getValue() == 0) { colorIdx++; continue; }
                double angle = 360.0 * entry.getValue() / total;
                g2.setColor(colors[colorIdx % colors.length]);
                g2.fillArc(x, y, w, h, (int) startAngle, (int) Math.ceil(angle));
                g2.fillRect(w + 80, legendY, 20, 20);
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.PLAIN, 14));
                g2.drawString(entry.getKey() + " (" + String.format("%.1f", 100.0 * entry.getValue() / total) + "%)", w + 110, legendY + 15);
                startAngle += angle;
                colorIdx++;
                legendY += 30;
            }
            g2.setColor(Color.DARK_GRAY);
            g2.drawOval(x, y, w, h);
        }
    }
}
