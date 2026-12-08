package game;

import entities.Apple;
import entities.Enemy;
import entities.Entity;
import entities.Snake;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Regras e estado principal do jogo. */
public class Game {
    private final int colunas;
    private final int linhas;
    private final Random random = new Random();
    private final CollisionManager collisionManager = new CollisionManager();

    private Snake snake;
    private Apple apple;
    private Enemy enemy;
    private int pontos;
    private boolean gameOver;
    private boolean pausado;

    public Game(int colunas, int linhas) {
        if (colunas < 10 || linhas < 8) {
            throw new IllegalArgumentException("O tabuleiro precisa ter pelo menos 10 colunas e 8 linhas.");
        }
        this.colunas = colunas;
        this.linhas = linhas;
        reiniciar();
    }

    public void atualizar() {
        if (gameOver || pausado) return;

        snake.move();
        enemy.move(colunas);

        if (collisionManager.foraDoTabuleiro(snake, colunas, linhas) ||
                snake.hitsSelf() || collisionManager.mesmaPosicao(snake, enemy)) {
            gameOver = true;
            return;
        }

        if (collisionManager.mesmaPosicao(snake, apple)) {
            pontos += 10;
            snake.grow();
            posicionarApple();
        }
    }

    public void reiniciar() {
        pontos = 0;
        gameOver = false;
        pausado = false;
        snake = new Snake(colunas / 2, linhas / 2);
        enemy = new Enemy(colunas - 4, 3);
        posicionarApple();
    }

    private void posicionarApple() {
        int tentativas = 0;
        do {
            apple = new Apple(random.nextInt(colunas), random.nextInt(linhas));
            tentativas++;
        } while ((apple.getX() == snake.getX() && apple.getY() == snake.getY() ||
                  apple.getX() == enemy.getX() && apple.getY() == enemy.getY() ||
                  snake.getSegments().stream().anyMatch(s -> s.getX() == apple.getX() && s.getY() == apple.getY()))
                  && tentativas < colunas * linhas * 2);
    }

    public void mudarDirecao(Snake.Direction direcao) {
        snake.setDirection(direcao);
    }

    /** Retorna as entidades em uma lista; o desenho usa polimorfismo. */
    public List<Entity> getEntidades() {
        List<Entity> entidades = new ArrayList<>();
        entidades.add(snake);
        entidades.add(apple);
        entidades.add(enemy);
        return entidades;
    }

    public int getPontos() {
        return pontos;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void pausar() {
        if (!gameOver) {
            pausado = true;
        }
    }

    public void continuar() {
        pausado = false;
    }

    public void alternarPausa() {
        if (!gameOver) {
            pausado = !pausado;
        }
    }

    public boolean isPausado() {
        return pausado;
    }

    public int getColunas() {
        return colunas;
    }

    public int getLinhas() {
        return linhas;
    }
}
