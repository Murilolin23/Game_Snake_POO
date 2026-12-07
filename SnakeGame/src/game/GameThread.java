package game;

import interfaces.MainFramePanel;

import javax.swing.SwingUtilities;
import java.lang.reflect.InvocationTargetException;

/** Thread responsável por atualizar o jogo em intervalos regulares. */
public class GameThread extends Thread {
    private final Game game;
    private final MainFramePanel janela;
    private volatile boolean executando = true;

    public GameThread(Game game, MainFramePanel janela) {
        super("GameThread");
        this.game = game;
        this.janela = janela;
    }

    @Override
    public void run() {
        while (executando) {
            try {
                SwingUtilities.invokeAndWait(() -> {
                    game.atualizar();
                    janela.atualizar(game.getEntidades(), game.getPontos(), game.isGameOver(), game.isPausado());
                });
                Thread.sleep(130);
            } catch (InterruptedException e) {
                interrupt();
                break;
            } catch (InvocationTargetException e) {
                e.getCause().printStackTrace();
                break;
            }
        }
    }

    public void pararJogo() {
        executando = false;
        interrupt();
    }
}
