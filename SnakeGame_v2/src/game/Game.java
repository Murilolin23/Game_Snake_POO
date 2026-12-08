package game;

import Snake.Desenhavel;
import Snake.MainFramePanel;
import Snake.Sprites;
import entities.Muro;
import entities.Rato;
import entities.Snake;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

public class Game {

    public static final int COLUNAS = 24;
    public static final int LINHAS = 24;

    private static final int INTERVALO_MS = 140;
    // O rato anda a cada N ticks (a cobra anda a todo tick)
    private static final int INTERVALO_RATO = 2;

    private final MainFramePanel janela;
    private final CollisionManager collisions = new CollisionManager();
    private final GameThread gameThread;

    private Snake snake;
    private Rato rato;
    private MuroManager muros;

    private int pontos;
    private int ticks;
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

        ticks++;

        // Move a cobra
        snake.mover();

        // Verifica colisões (corpo e muros)
        if (collisions.isGameOver(snake, muros)) {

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

        // Verifica se a cobra comeu o rato
        if (collisions.ateRato(snake, rato)) {

            snake.crescer();

            pontos += 10;

            // O rato reaparece e, a cada rato comido, nasce um muro novo
            boolean temEspaco = rato.reposicionar();
            muros.criarMuro(snake, rato);

            // Se não sobrou lugar para o rato, o jogador venceu
            if (!temEspaco) {

                gameOver = true;

                gameThread.stop();

                SwingUtilities.invokeLater(() ->
                    janela.mostrarMensagem(
                        "VOCÊ VENCEU! - pressione R"
                    )
                );
            }
        }

        // Rato e muros móveis andam
        if (ticks % INTERVALO_RATO == 0) {
            rato.mover();
        }
        muros.mover();

        // Atualiza a tela
        renderizar();
    }

    // Controles da cobra (chamados pelo GameKeyHandler)
    public synchronized void irParaCima() {
        if (!gameOver) {
            snake.irParaCima();
        }
    }

    public synchronized void irParaBaixo() {
        if (!gameOver) {
            snake.irParaBaixo();
        }
    }

    public synchronized void irParaEsquerda() {
        if (!gameOver) {
            snake.irParaEsquerda();
        }
    }

    public synchronized void irParaDireita() {
        if (!gameOver) {
            snake.irParaDireita();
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

        snake = new Snake(COLUNAS, LINHAS);

        muros = new MuroManager(COLUNAS, LINHAS);

        rato = new Rato(COLUNAS, LINHAS, snake);

        // Regra de "célula livre" para o rato (e para ele reaparecer): dentro do mapa, fora da cobra e dos muros
        rato.setCelulaLivre((x, y) ->
            x >= 0 && y >= 0 && x < COLUNAS && y < LINHAS
                && !snake.ocupa(x, y)
                && !muros.colide(x, y)
        );

        pontos = 0;

        ticks = 0;

        gameOver = false;
    }

    // Atualiza os elementos gráficos
    private void renderizar() {

        List<Desenhavel> entidades = new ArrayList<>();

        // muros: o primeiro desenho é do fundo; depois rato e cobra
        for (Muro m : muros.getMuros()) {
            entidades.add(m);
        }
        entidades.add(rato);

        // a Snake desenha pelo Sprites (Desenhavel é uma interface funcional)
        List<java.awt.Point> corpo = snake.getCorpo();
        entidades.add(g -> Sprites.desenharCobra(g, corpo));

        int pontosAtuais = pontos;

        SwingUtilities.invokeLater(() ->
            janela.atualizar(entidades, pontosAtuais)
        );
    }

    // Informa se o jogo terminou
    public boolean isGameOver() {
        return gameOver;
    }

    // Usados nos testes
    public synchronized Snake getSnake() {
        return snake;
    }

    public synchronized Rato getRato() {
        return rato;
    }

    public synchronized MuroManager getMuros() {
        return muros;
    }

    public synchronized int getPontos() {
        return pontos;
    }
}
