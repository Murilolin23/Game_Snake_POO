package input;

import entities.Snake;
import game.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

/** Traduz as teclas pressionadas em comandos para o jogo. */
public class GameKeyHandler extends KeyAdapter {
    private final Game game;

    public GameKeyHandler(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_R:
                game.reiniciar();
                break;
            default:
                // Enquanto estiver pausado ou após o fim do jogo,
                // os comandos de movimentação são ignorados.
                if (game.isPausado() || game.isGameOver()) {
                    return;
                }

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                    case KeyEvent.VK_W:
                        game.mudarDirecao(Snake.Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                    case KeyEvent.VK_S:
                        game.mudarDirecao(Snake.Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                    case KeyEvent.VK_A:
                        game.mudarDirecao(Snake.Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                    case KeyEvent.VK_D:
                        game.mudarDirecao(Snake.Direction.RIGHT);
                        break;
                    default:
                        break;
                }
                break;
        }
    }
}
