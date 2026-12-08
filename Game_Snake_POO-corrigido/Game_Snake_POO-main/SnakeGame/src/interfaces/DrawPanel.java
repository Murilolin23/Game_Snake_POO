package interfaces;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

public class DrawPanel extends JPanel {
    public static final int CELULA = 30;

    private static final Color GRAMA_1 = new Color(170, 215, 81);
    private static final Color GRAMA_2 = new Color(162, 209, 73);

    private final int colunas;
    private final int linhas;
    private volatile List<Desenhavel> entidades = new ArrayList<>();

    public DrawPanel(int colunas, int linhas) {
        this.colunas = colunas;
        this.linhas = linhas;
        setPreferredSize(new Dimension(colunas * CELULA, linhas * CELULA));
        setBackground(GRAMA_1);
        setFocusable(true);
    }

    public DrawPanel() {
        this(24, 24);
    }

    public void setEntidades(List<? extends Desenhavel> novas) {
        this.entidades = new ArrayList<>(novas);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        desenharFundo(g2);

        for (Desenhavel d : entidades) {
            Graphics2D copia = (Graphics2D) g2.create();
            d.desenhar(copia);
            copia.dispose();
        }
    }

    private void desenharFundo(Graphics2D g2) {
        for (int y = 0; y < linhas; y++) {
            for (int x = 0; x < colunas; x++) {
                g2.setColor((x + y) % 2 == 0 ? GRAMA_1 : GRAMA_2);
                g2.fillRect(x * CELULA, y * CELULA, CELULA, CELULA);
            }
        }
    }
}
