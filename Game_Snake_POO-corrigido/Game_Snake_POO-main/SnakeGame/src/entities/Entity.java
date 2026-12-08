package entities;

import interfaces.Desenhavel;

// Base das entidades do mapa. Posição em células da grade (não em pixels).
public abstract class Entity implements Desenhavel {

    // volatile: a thread do jogo escreve e a thread de desenho (Swing) lê
    protected volatile int x;
    protected volatile int y;

    public Entity(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosicao(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean estaEm(int cx, int cy) {
        return x == cx && y == cy;
    }

}
