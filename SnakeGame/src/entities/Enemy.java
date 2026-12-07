package entities;

import java.awt.Color;
import java.awt.Graphics2D;

/** Inimigo que patrulha horizontalmente o tabuleiro. */
public class Enemy extends Entity {
    private int direcao = 1;

    public Enemy(int x, int y) {
        super(x, y);
    }

    public void move(int colunas) {
        if (x >= colunas - 2) direcao = -1;
        else if (x <= 1) direcao = 1;
        x += direcao;
    }

    @Override
    public void desenhar(Graphics2D g, int tamanhoCelula) {
        int px = x * tamanhoCelula;
        int py = y * tamanhoCelula;
        int margem = 3;
        g.setColor(new Color(120, 65, 155));
        g.fillRoundRect(px + margem, py + margem,
                tamanhoCelula - margem * 2, tamanhoCelula - margem * 2, 10, 10);
        g.setColor(Color.WHITE);
        g.fillOval(px + 7, py + 8, 5, 5);
        g.fillOval(px + tamanhoCelula - 12, py + 8, 5, 5);
        g.setColor(Color.BLACK);
        g.fillOval(px + 9, py + 10, 2, 2);
        g.fillOval(px + tamanhoCelula - 10, py + 10, 2, 2);
    }
}
