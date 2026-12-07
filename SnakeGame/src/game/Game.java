package game;


package game;

import Snake.Desenhavel;
import Snake.MainFramePanel;
import entities.Apple;
import entities.Snake;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

public class Game {

    public static final int COLUNAS = 24;
    public static final int LINHAS = 24;

    private static final int INTERVALO_MS = 140;

    private final MainFramePanel janela;
    private final CollisionManager collisions = new CollisionManager();
    private final GameThread gameThread;

    private Snake snake;
    private Apple apple;

    private int pontos;
    private volatile boolean gameOver;

    // Construtor
    public Game() {
        janela = new MainFramePanel(COLUNAS, LINHAS);

        janela.setTeclado(new input.GameKeyHandler(this));

        gameThread = new GameThread(this, INTERVALO_MS);

        reiniciarEstado();
        renderizar();
    }

    // Inicia o jogo
    public void iniciar() {
        janela.setVisible(true);

        janela.getDrawPanel().requestFocusInWindow();

        gameThread.start();
    }

    // Executa um ciclo do jogo
    public synchronized void tick() {

        if (gameOver) {
            return;
        }

        // Move a cobra
        snake.move();

        // Verifica colisões
        if (collisions.isGameOver(snake, COLUNAS, LINHAS)) {

            gameOver = true;

            gameThread.stop();

            renderizar();

            SwingUtilities.invokeLater(() ->
                janela.mostrarMensagem(
                    "GAME OVER - pressione R para reiniciar"
                )
            );

            return;
        }

        // Verifica se a cobra comeu a maçã
        if (collisions.ateApple(snake, apple)) {

            snake.grow();

            pontos += 10;

            apple.reposition(COLUNAS, LINHAS, snake);

            // Verifica se o jogador venceu
            if (snake.getLength() == COLUNAS * LINHAS) {

                gameOver = true;

                gameThread.stop();

                SwingUtilities.invokeLater(() ->
                    janela.mostrarMensagem(
                        "VOCÊ VENCEU! - pressione R"
                    )
                );
            }
        }

        // Atualiza a tela
        renderizar();
    }

    // Altera a direção da cobra
    public synchronized void mudarDirecao(Snake.Direction direction) {

        if (!gameOver) {
            snake.setDirection(direction);
        }
    }

    // Reinicia o jogo
    public synchronized void reiniciar() {

        gameThread.stop();

        reiniciarEstado();

        renderizar();

        SwingUtilities.invokeLater(() ->
            janela.mostrarMensagem("")
        );

        gameThread.start();

        janela.getDrawPanel().requestFocusInWindow();
    }

    // Reinicializa os dados da partida
    private void reiniciarEstado() {

        snake = new Snake(COLUNAS / 2, LINHAS / 2);

        apple = new Apple(COLUNAS, LINHAS, snake);

        pontos = 0;

        gameOver = false;
    }

    // Atualiza os elementos gráficos
    private void renderizar() {

        List<Desenhavel> entidades = new ArrayList<>();

        entidades.add(apple);
        entidades.add(snake);

        int pontosAtuais = pontos;

        SwingUtilities.invokeLater(() ->
            janela.atualizar(entidades, pontosAtuais)
        );
    }

    // Informa se o jogo terminou
    public boolean isGameOver() {
        return gameOver;
    }
}
