
package game;

import interfaces.Desenhavel;
import interfaces.MainFramePanel;
import interfaces.Sprites;
import entities.Rato;
import entities.Snake;

import main.MenuPrincipal;
import main.PauseMenu;

import java.util.ArrayList;
import java.util.List;

import javax.swing.SwingUtilities;

public class Game {

    public static final int COLUNAS = 24;
    public static final int LINHAS = 24;

    private static final int INTERVALO_MS = 140;

    // O rato anda a cada N ticks
    private static final int INTERVALO_RATO = 2;

    private final MainFramePanel janela;

    private final CollisionManager collisions = new CollisionManager();

    private final MuroManager muros = new MuroManager(COLUNAS, LINHAS);

    private final GameThread gameThread;

    private Snake snake;
    private Rato rato;

    private int pontos;
    private int ticks;

    private volatile boolean gameOver;
    private volatile boolean pausado;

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

        if (gameOver || pausado) {
            return;
        }

        // Move a cobra
        snake.mover();

        // Verifica colisões
        if (collisions.isGameOver(snake, COLUNAS, LINHAS, muros)) {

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

            // Se não há mais onde colocar o rato, o jogador venceu
            if (!rato.reposicionar()) {

                gameOver = true;

                gameThread.stop();

                renderizar();

                SwingUtilities.invokeLater(() ->
                        janela.mostrarMensagem(
                                "VOCÊ VENCEU! - pressione R"
                        )
                );

                return;
            }

            // A cada rato comido surge um muro novo
            muros.criarMuro(snake, rato);
        }

        // Move o rato e os muros móveis
        ticks++;

        if (ticks % INTERVALO_RATO == 0) {
            rato.mover();
        }

        muros.mover();

        // Atualiza a tela
        renderizar();
    }

    // Altera a direção da cobra
    public synchronized void mudarDirecao(String direcao) {

        if (gameOver || pausado) {
            return;
        }

        switch (direcao) {

            case "CIMA":
                snake.irParaCima();
                break;

            case "BAIXO":
                snake.irParaBaixo();
                break;

            case "ESQUERDA":
                snake.irParaEsquerda();
                break;

            case "DIREITA":
                snake.irParaDireita();
                break;

            default:
                break;
        }
    }

    // Pausa o jogo
    public synchronized void pausar() {

        if (gameOver || pausado) {
            return;
        }

        pausado = true;

        // Interrompe a thread da partida
        gameThread.stop();

        // Abre o menu de pausa
        SwingUtilities.invokeLater(() ->
                new PauseMenu(janela, this).setVisible(true)
        );
    }

    // Continua a partida
    public synchronized void continuar() {

        if (!pausado || gameOver) {
            return;
        }

        pausado = false;

        // Inicia novamente a thread
        gameThread.start();

        janela.getDrawPanel().requestFocusInWindow();
    }

    // Volta ao menu principal
    public synchronized void voltarMenuPrincipal() {

        gameThread.stop();

        janela.dispose();

        SwingUtilities.invokeLater(() ->
                new MenuPrincipal().setVisible(true)
        );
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

        muros.limpar();

        rato = new Rato(COLUNAS, LINHAS, snake);

        // O rato só pode aparecer em células livres
        rato.setCelulaLivre((x, y) ->
                x >= 0 && y >= 0 && x < COLUNAS && y < LINHAS
                        && !snake.ocupa(x, y)
                        && !muros.colide(x, y)
        );

        rato.reposicionar();

        pontos = 0;

        ticks = 0;

        gameOver = false;

        pausado = false;
    }

    // Atualiza os elementos gráficos
    private void renderizar() {

        List<Desenhavel> entidades = new ArrayList<>();

        entidades.addAll(muros.getMuros());

        entidades.add(rato);

        // A cobra é desenhada pelo Sprites
        final List<java.awt.Point> corpo = snake.getCorpo();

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
}
