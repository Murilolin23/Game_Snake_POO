package entities;

import java.awt.Color;
import java.awt.Graphics2D;

/** Comida que aumenta a pontuação e o tamanho da cobra. */
public class Apple extends Entity {
    public Apple(int x, int y) {
        super(x, y);
    }

    @Override
    public void desenhar(Graphics2D g, int tamanhoCelula) {
        int px = x * tamanhoCelula;
        int py = y * tamanhoCelula;
        g.setColor(new Color(220, 45, 55));
        g.fillOval(px + 5, py + 7, tamanhoCelula - 10, tamanhoCelula - 11);
        g.setColor(new Color(40, 145, 70));
        g.fillOval(px + tamanhoCelula / 2, py + 3, 9, 5);
        g.setColor(new Color(120, 75, 35));
        g.drawLine(px + tamanhoCelula / 2, py + 5, px + tamanhoCelula / 2 + 1, py + 9);
    }
}
