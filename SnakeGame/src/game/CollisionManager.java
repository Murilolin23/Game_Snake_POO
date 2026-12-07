package game;

import entities.Entity;
import entities.Snake;

/** Centraliza as verificações de colisão do jogo. */
public class CollisionManager {
    public boolean mesmaPosicao(Entity a, Entity b) {
        return a.getX() == b.getX() && a.getY() == b.getY();
    }

    public boolean foraDoTabuleiro(Snake snake, int colunas, int linhas) {
        return snake.getX() < 0 || snake.getX() >= colunas ||
               snake.getY() < 0 || snake.getY() >= linhas;
    }
}
