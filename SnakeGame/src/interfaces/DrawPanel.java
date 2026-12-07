package interfaces;

import entities.Desenhavel;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

/** Painel responsável por desenhar o tabuleiro e as entidades. */
public class DrawPanel extends JPanel {
    public static final int CELULA = 30;

    private final int colunas;
    private final int linhas;
    private List<? extends Desenhavel> entidades = new ArrayList<>();

    public DrawPanel(int colunas, int linhas) {
        this.colunas = colunas;
        this.linhas = linhas;
        setPreferredSize(new Dimension(colunas * CELULA, linhas * CELULA));
        setBackground(new Color(22, 27, 35));
        setFocusable(true);
    }

    public void setEntidades(List<? extends Desenhavel> entidades) {
        this.entidades = new ArrayList<>(entidades);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        Graphics2D g = (Graphics2D) graphics.create();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(new Color(39, 47, 58));
        for (int x = 0; x <= colunas; x++) {
            g.drawLine(x * CELULA, 0, x * CELULA, linhas * CELULA);
        }
        for (int y = 0; y <= linhas; y++) {
            g.drawLine(0, y * CELULA, colunas * CELULA, y * CELULA);
        }

        // Cada tipo concreto desenha a si próprio (polimorfismo).
        for (Desenhavel entidade : entidades) {
            entidade.desenhar(g, CELULA);
        }
        g.dispose();
    }
}
