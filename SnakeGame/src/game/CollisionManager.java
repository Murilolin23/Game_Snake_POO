package game;

import entities.Apple;
import entities.Snake;

import java.awt.Point;
import java.util.List;

public class CollisionManager {

    // Verifica se a cobra bateu nas paredes
    public boolean hitWall(Snake snake, int columns, int rows) {

        Point head = snake.getHead();

        return head.x < 0
                || head.y < 0
                || head.x >= columns
                || head.y >= rows;
    }

    // Verifica se a cobra bateu no próprio corpo
    public boolean hitSelf(Snake snake) {

        List<Point> body = snake.getBody();

        Point head = body.get(0);

        for (int i = 1; i < body.size(); i++) {

            if (head.equals(body.get(i))) {
                return true;
            }
        }

        return false;
    }

    // Verifica se a cobra comeu a maçã
    public boolean ateApple(Snake snake, Apple apple) {

        Point head = snake.getHead();

        return head.x == apple.getX()
                && head.y == apple.getY();
    }

    // Verifica se aconteceu alguma colisão que encerra o jogo
    public boolean isGameOver(Snake snake, int columns, int rows) {

        return hitWall(snake, columns, rows)
                || hitSelf(snake);
    }
}
