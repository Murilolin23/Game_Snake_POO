package game;

import entities.Rato;
import entities.Snake;

import java.awt.Point;

public class CollisionManager {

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
    // (a cobra atravessa as bordas do mapa, então não existe colisão com a borda)
    public boolean isGameOver(Snake snake, MuroManager muros) {
        return hitSelf(snake) || hitMuro(snake, muros);
    }

}
