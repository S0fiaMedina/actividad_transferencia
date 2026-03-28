package org.universidad.view.product;

import org.universidad.model.product.Product;
import org.universidad.view.base.ViewUtilities;
import org.universidad.view.base.WindowUtilities;

import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Vista de reporte para productos.
 *
 * <p>Renderiza un grafico circular dentro de un {@link JInternalFrame}, agrupando
 * los productos por tipo para mostrar su distribucion porcentual.</p>
 */
public class ProductReport {

    private JInternalFrame internalFrame;
    private PieChartPanel chartPanel;

    /**
     * Construye la ventana interna del reporte y su panel principal.
     * El panel principal contiene un titulo y el grafico circular para mostrar la distribucion de productos por tipo.
     */
    public ProductReport() {
        this.internalFrame = WindowUtilities.createInternalFrame("Reporte de Productos", 700, 500);
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        mainPanel.add(ViewUtilities.createMainTitle("Reporte de Productos por Tipo"), BorderLayout.NORTH);
        chartPanel = new PieChartPanel();
        mainPanel.add(chartPanel, BorderLayout.CENTER);
        this.internalFrame.add(mainPanel);
    }

    /**
     * Actualiza la informacion del grafico a partir del listado de productos.
     * Cuenta cuántos productos hay de cada tipo y actualiza el grafico circular para reflejar esta distribucion.
     * @param products lista de productos a consolidar por tipo.
     */
    public void updateData(List<Product> products) {
        Map<String, Integer> data = new LinkedHashMap<>();
        for (Product p : products) {
            if (p.getProductType() != null) {
                String key = p.getProductType().getDisplayName();
                data.put(key, data.getOrDefault(key, 0) + 1);
            }
        }
        chartPanel.setData(data);
    }

    /**
     * Muestra la ventana interna del reporte en primer plano.
     * Asegura que la ventana esté visible, seleccionada y al frente de otras ventanas internas, y la desiconiza si está minimizada.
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
     * Retorna la ventana interna asociada al reporte.
     * Permite acceder a esta ventana para mostrarla o manipularla desde otras partes de la aplicación.
     * @return {@link JInternalFrame} del reporte de productos.
     */
    public JInternalFrame getInternalFrame() {
        return internalFrame;
    }

    /**
     * Panel encargado de dibujar el grafico circular y su leyenda.
     * Utiliza un mapa de datos para representar las categorias y sus cantidades, y un arreglo de colores para diferenciar visualmente cada categoria en el grafico.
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

        /**
         * Establece los datos a mostrar en el grafico.
         * Recibe un mapa donde las claves son las categorias (por ejemplo, tipos de productos) y los valores son las cantidades correspondientes a cada categoria.
         *
         * @param data mapa con etiqueta y cantidad por categoria.
         */
        public void setData(Map<String, Integer> data) {
            this.data = data;
            repaint();
        }

        /**
         * Dibuja el grafico circular y su leyenda para los datos actuales.
         * Calcula el total de elementos para determinar el porcentaje de cada categoria, y dibuja un arco para cada categoria en el grafico circular utilizando colores personalizados.         *
         * @param g contexto grafico proporcionado por Swing.
         */
        @Override
        protected void paintComponent(Graphics g) {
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
            int legendY = 60;
            for (Map.Entry<String, Integer> entry : data.entrySet()) {
                if (entry.getValue() == 0) { colorIdx++; continue; }
                double angle = 360.0 * entry.getValue() / total;
                g2.setColor(colors[colorIdx % colors.length]);
                g2.fillArc(x, y, w, h, (int) startAngle, (int) Math.ceil(angle));
                g2.fillRect(w + 80, legendY, 20, 20);
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("Arial", Font.PLAIN, 13));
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
