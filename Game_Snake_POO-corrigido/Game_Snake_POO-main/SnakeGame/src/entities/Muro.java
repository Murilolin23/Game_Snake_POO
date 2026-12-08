package entities;

import interfaces.Movable;

import java.awt.Graphics2D;
import java.util.Random;
import java.util.function.BiPredicate;

import interfaces.Sprites;

// Obstáculo do mapa. Pode ser um muro normal (parado) ou um muro móvel (anda em linha reta e volta).
public class Muro extends Entity implements Movable {

    private final boolean movel;
    private int dx = 0;
    private int dy = 0;
    // Diz se uma célula (x, y) está livre para o muro entrar; definido por quem cria o muro
    private BiPredicate<Integer, Integer> celulaLivre;

    // Sobrecarga de construtor: muro normal (parado) por padrão
    public Muro(int x, int y) {
        this(x, y, false);
    }

    public Muro(int x, int y, boolean movel) {
        super(x, y);
        this.movel = movel;
        if (movel) {
            // sorteia se o muro vai andar na horizontal ou na vertical
            if (new Random().nextBoolean()) {
                dx = 1;
            } else {
                dy = 1;
            }
        }
    }

    public boolean isMovel() {
        return movel;
    }

    public void setCelulaLivre(BiPredicate<Integer, Integer> celulaLivre) {
        this.celulaLivre = celulaLivre;
    }

    // Muro normal não faz nada; muro móvel anda 1 célula e inverte o sentido ao encontrar obstáculo
    @Override
    public void mover() {
        if (!movel || celulaLivre == null) {
            return;
        }
        if (!celulaLivre.test(x + dx, y + dy)) {
            dx = -dx;
            dy = -dy;
        }
        if (celulaLivre.test(x + dx, y + dy)) {
            x += dx;
            y += dy;
        }
    }

    // Sobrescrita de Desenhavel.desenhar
    @Override
    public void desenhar(Graphics2D g) {
        Sprites.desenharMuro(g, x, y, movel);
    }

    @Override
    public String toString() {
        return "Muro(" + x + ", " + y + (movel ? ", móvel)" : ")");
    }

}
