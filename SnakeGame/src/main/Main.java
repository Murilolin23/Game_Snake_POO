package main;

import game.Game;
import game.GameThread;
import input.GameKeyHandler;
import interfaces.MainFramePanel;

import javax.swing.SwingUtilities;

public class Main {
    private static final int COLUNAS = 24;
    private static final int LINHAS = 18;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Game game = new Game(COLUNAS, LINHAS);
            GameKeyHandler teclado = new GameKeyHandler(game);
            MainFramePanel janela = new MainFramePanel(COLUNAS, LINHAS, game, teclado);
            janela.atualizar(game.getEntidades(), game.getPontos(), game.isGameOver(), game.isPausado());
            janela.setVisible(true);

            GameThread thread = new GameThread(game, janela);
            thread.start();
        });
    }
}
