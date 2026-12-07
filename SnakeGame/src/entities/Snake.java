package entities;

import java.awt.Color;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Personagem controlado pelo jogador. */
public class Snake extends Entity {
    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private final List<SnakeSegment> segments = new ArrayList<>();
    private Direction direction = Direction.RIGHT;
    private Direction nextDirection = Direction.RIGHT;

    public Snake(int x, int y) {
        this(x, y, 3);
    }

    /** Construtor sobrecarregado: permite escolher o tamanho inicial da cobra. */
    public Snake(int x, int y, int tamanhoInicial) {
        super(x, y);
        int quantidade = Math.max(1, tamanhoInicial);
        for (int i = 1; i < quantidade; i++) {
            segments.add(new SnakeSegment(x - i, y));
        }
    }

    public void setDirection(Direction novaDirecao) {
        if (novaDirecao == null) return;
        boolean sentidoOposto =
                (direction == Direction.UP && novaDirecao == Direction.DOWN) ||
                (direction == Direction.DOWN && novaDirecao == Direction.UP) ||
                (direction == Direction.LEFT && novaDirecao == Direction.RIGHT) ||
                (direction == Direction.RIGHT && novaDirecao == Direction.LEFT);
        if (!sentidoOposto) nextDirection = novaDirecao;
    }

    public void move() {
        direction = nextDirection;

        for (int i = segments.size() - 1; i > 0; i--) {
            SnakeSegment anterior = segments.get(i - 1);
            segments.get(i).setPosition(anterior.getX(), anterior.getY());
        }
        if (!segments.isEmpty()) {
            segments.get(0).setPosition(x, y);
        }

        switch (direction) {
            case UP:    y--; break;
            case DOWN:  y++; break;
            case LEFT:  x--; break;
            case RIGHT: x++; break;
            default: break;
        }
    }

    public void grow() {
        int tailX = x;
        int tailY = y;
        if (!segments.isEmpty()) {
            SnakeSegment cauda = segments.get(segments.size() - 1);
            tailX = cauda.getX();
            tailY = cauda.getY();
        }
        segments.add(new SnakeSegment(tailX, tailY));
    }

    public boolean hitsSelf() {
        for (SnakeSegment segment : segments) {
            if (segment.getX() == x && segment.getY() == y) return true;
        }
        return false;
    }

    public List<SnakeSegment> getSegments() {
        return Collections.unmodifiableList(segments);
    }

    @Override
    public void desenhar(Graphics2D g, int tamanhoCelula) {
        for (int i = segments.size() - 1; i >= 0; i--) {
            segments.get(i).desenhar(g, tamanhoCelula);
        }

        int px = x * tamanhoCelula;
        int py = y * tamanhoCelula;
        int margem = 2;
        g.setColor(new Color(25, 125, 65));
        g.fillRoundRect(px + margem, py + margem,
                tamanhoCelula - margem * 2, tamanhoCelula - margem * 2, 11, 11);

        // Olhos simples, posicionados conforme a direção da cabeça.
        g.setColor(Color.WHITE);
        int olho1X = px + tamanhoCelula / 2 - 6;
        int olho2X = px + tamanhoCelula / 2 + 2;
        int olhoY = py + tamanhoCelula / 2 - 4;
        if (direction == Direction.UP || direction == Direction.DOWN) {
            olho1X = px + tamanhoCelula / 2 - 5;
            olho2X = px + tamanhoCelula / 2 + 1;
            olhoY = direction == Direction.UP ? py + 5 : py + tamanhoCelula - 10;
        } else {
            olhoY = py + tamanhoCelula / 2 - 4;
            if (direction == Direction.LEFT) {
                olho1X = px + 5;
                olho2X = px + 5;
                olhoY = py + tamanhoCelula / 2 - 5;
            } else {
                olho1X = px + tamanhoCelula - 10;
                olho2X = px + tamanhoCelula - 10;
            }
        }
        g.fillOval(olho1X, olhoY, 4, 4);
        g.fillOval(olho2X, olhoY + 7, 4, 4);
    }
}
