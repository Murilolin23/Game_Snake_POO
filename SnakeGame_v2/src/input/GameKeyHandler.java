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
            case KeyEvent.VK_UP, KeyEvent.VK_W -> game.irParaCima();
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> game.irParaBaixo();
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> game.irParaEsquerda();
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> game.irParaDireita();
            case KeyEvent.VK_R -> game.reiniciar();
            default -> { }
        }
    }

}
