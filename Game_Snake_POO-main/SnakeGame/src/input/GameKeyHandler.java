package input;

import game.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyHandler extends KeyAdapter {

    private final Game game;

    public GameKeyHandler(Game game) {
        this.game = game;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
            case KeyEvent.VK_W:
                game.mudarDirecao("CIMA");
                break;
            case KeyEvent.VK_DOWN:
            case KeyEvent.VK_S:
                game.mudarDirecao("BAIXO");
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                game.mudarDirecao("ESQUERDA");
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                game.mudarDirecao("DIREITA");
                break;
            case KeyEvent.VK_R:
                game.reiniciar();
                break;
            default:
                break;
        }
    }
}
