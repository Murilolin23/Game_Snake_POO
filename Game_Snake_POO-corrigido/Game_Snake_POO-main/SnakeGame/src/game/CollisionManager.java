package game;

import entities.Rato;
import entities.Snake;

import java.awt.Point;

public class CollisionManager {

    // Verifica se a cobra saiu do mapa (a cobra atravessa as bordas, então normalmente é false)
    public boolean hitWall(Snake snake, int columns, int rows) {

        Point head = snake.getCabeca();

        return head.x < 0
                || head.y < 0
                || head.x >= columns
                || head.y >= rows;
    }

    // Verifica se a cobra bateu no próprio corpo
    public boolean hitSelf(Snake snake) {
        return snake.colidiuComCorpo();
    }

    // Verifica se a cobra bateu em algum muro
    public boolean hitMuro(Snake snake, MuroManager muros) {

        Point head = snake.getCabeca();

        return muros.colide(head.x, head.y);
    }

    // Verifica se a cobra comeu o rato
    public boolean ateRato(Snake snake, Rato rato) {

        Point head = snake.getCabeca();

        return rato.estaEm(head.x, head.y);
    }

    // Verifica se aconteceu alguma colisão que encerra o jogo
    public boolean isGameOver(Snake snake, int columns, int rows, MuroManager muros) {

        return hitWall(snake, columns, rows)
                || hitSelf(snake)
                || hitMuro(snake, muros);
    }
}
