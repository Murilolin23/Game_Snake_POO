package entities;

import java.awt.Color;
import java.awt.Graphics2D;

/** Um segmento do corpo da cobrinha. */
public class SnakeSegment extends Entity {
    public SnakeSegment(int x, int y) {
        super(x, y);
    }

    @Override
    public void desenhar(Graphics2D g, int tamanhoCelula) {
        int margem = 3;
        int px = x * tamanhoCelula;
        int py = y * tamanhoCelula;
        g.setColor(new Color(46, 160, 85));
        g.fillRoundRect(px + margem, py + margem,
                tamanhoCelula - margem * 2, tamanhoCelula - margem * 2, 9, 9);
    }
}
