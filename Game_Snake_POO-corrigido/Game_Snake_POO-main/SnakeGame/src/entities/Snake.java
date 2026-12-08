package entities;

import java.awt.Point;
import java.util.ArrayList;

public class Snake {
    private ArrayList<Point> corpo = new ArrayList<>();
    private int colunas;
    private int linhas;
    private String direcao = "DIREITA";
    private String proximaDirecao = "DIREITA";
    private boolean vaiCrescer = false;

    public Snake() {
        this(24, 24);
    }

    public Snake(int colunas, int linhas) {
        this.colunas = colunas;
        this.linhas = linhas;

        int meioX = colunas / 2;
        int meioY = linhas / 2;

        corpo.add(new Point(meioX, meioY));
        corpo.add(new Point(meioX - 1, meioY));
        corpo.add(new Point(meioX - 2, meioY));
    }

    public synchronized void mover() {
        direcao = proximaDirecao;

        Point cabeca = corpo.get(0);
        int x = cabeca.x;
        int y = cabeca.y;

        if (direcao.equals("CIMA")) {
            y = y - 1;
        } else if (direcao.equals("BAIXO")) {
            y = y + 1;
        } else if (direcao.equals("ESQUERDA")) {
            x = x - 1;
        } else if (direcao.equals("DIREITA")) {
            x = x + 1;
        }

        if (x < 0) {
            x = colunas - 1;
        }
        if (x >= colunas) {
            x = 0;
        }
        if (y < 0) {
            y = linhas - 1;
        }
        if (y >= linhas) {
            y = 0;
        }

        corpo.add(0, new Point(x, y));

        if (vaiCrescer) {
            vaiCrescer = false;
        } else {
            corpo.remove(corpo.size() - 1);
        }
    }

    public void irParaCima() {
        if (!direcao.equals("BAIXO")) {
            proximaDirecao = "CIMA";
        }
    }

    public void irParaBaixo() {
        if (!direcao.equals("CIMA")) {
            proximaDirecao = "BAIXO";
        }
    }

    public void irParaEsquerda() {
        if (!direcao.equals("DIREITA")) {
            proximaDirecao = "ESQUERDA";
        }
    }

    public void irParaDireita() {
        if (!direcao.equals("ESQUERDA")) {
            proximaDirecao = "DIREITA";
        }
    }

    public void crescer() {
        vaiCrescer = true;
    }

    public boolean colidiuComCorpo() {
        Point cabeca = corpo.get(0);
        for (int i = 1; i < corpo.size(); i++) {
            Point parte = corpo.get(i);
            if (parte.x == cabeca.x && parte.y == cabeca.y) {
                return true;
            }
        }
        return false;
    }

    public boolean ocupa(int x, int y) {
        for (int i = 0; i < corpo.size(); i++) {
            Point parte = corpo.get(i);
            if (parte.x == x && parte.y == y) {
                return true;
            }
        }
        return false;
    }

    public boolean ocupa(Point p) {
        return ocupa(p.x, p.y);
    }

    public Point getCabeca() {
        Point cabeca = corpo.get(0);
        return new Point(cabeca.x, cabeca.y);
    }

    public synchronized ArrayList<Point> getCorpo() {
        return new ArrayList<>(corpo);
    }

    public int getTamanho() {
        return corpo.size();
    }
}
