package game;

import entities.Muro;
import entities.Rato;
import entities.Snake;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Random;

// Guarda o ArrayList<Muro> e decide onde criar um muro novo quando a cobra come o rato.
public class MuroManager {

    // Distância mínima (em células) entre um muro novo e a cabeça da cobra, para não surgir "na cara" dela
    private static final int RAIO_SEGURANCA = 2;
    // Os muros móveis andam a cada N ticks do jogo
    private static final int INTERVALO_MOVIMENTO = 3;
    // Todo N-ésimo muro criado é móvel
    private static final int A_CADA_N_MOVEL = 3;

    private final ArrayList<Muro> muros = new ArrayList<>();
    private final Random random = new Random();
    private final int colunas;
    private final int linhas;
    private int ticks = 0;

    public MuroManager(int colunas, int linhas) {
        this.colunas = colunas;
        this.linhas = linhas;
    }

    // Cria um muro numa célula livre (fora da cobra, do rato e de outros muros).
    // Todo 3º muro é móvel. Devolve o muro criado, ou null se não houver espaço.
    public synchronized Muro criarMuro(Snake snake, Rato rato) {
        return criarMuro(snake, rato, (muros.size() + 1) % A_CADA_N_MOVEL == 0);
    }

    // Sobrecarga: quem chama escolhe se o muro é móvel ou não
    public synchronized Muro criarMuro(Snake snake, Rato rato, boolean movel) {
        Point cabeca = snake.getCabeca();
        ArrayList<int[]> livres = new ArrayList<>();
        for (int x = 0; x < colunas; x++) {
            for (int y = 0; y < linhas; y++) {
                if (!ocupada(x, y, snake, rato) && !pertoDaCabeca(x, y, cabeca)) {
                    livres.add(new int[]{x, y});
                }
            }
        }
        if (livres.isEmpty()) {
            return null;
        }
        int[] c = livres.get(random.nextInt(livres.size()));
        Muro muro = movel ? new Muro(c[0], c[1], true) : new Muro(c[0], c[1]);
        if (movel) {
            muro.setCelulaLivre((x, y) -> !ocupada(x, y, snake, rato));
        }
        muros.add(muro);
        return muro;
    }

    // A cobra atravessa as bordas, então a distância até a cabeça também "dá a volta" no mapa
    private boolean pertoDaCabeca(int x, int y, Point cabeca) {
        int dx = Math.abs(x - cabeca.x);
        int dy = Math.abs(y - cabeca.y);
        dx = Math.min(dx, colunas - dx);
        dy = Math.min(dy, linhas - dy);
        return dx <= RAIO_SEGURANCA && dy <= RAIO_SEGURANCA;
    }

    private boolean ocupada(int x, int y, Snake snake, Rato rato) {
        if (x < 0 || y < 0 || x >= colunas || y >= linhas) {
            return true;
        }
        return snake.ocupa(x, y)
                || (rato != null && rato.estaEm(x, y))
                || colide(x, y);
    }

    public synchronized boolean colide(int x, int y) {
        for (Muro m : muros) {
            if (m.estaEm(x, y)) {
                return true;
            }
        }
        return false;
    }

    // Move os muros móveis (a cada INTERVALO_MOVIMENTO ticks)
    public synchronized void mover() {
        ticks++;
        if (ticks % INTERVALO_MOVIMENTO != 0) {
            return;
        }
        for (Muro m : muros) {
            m.mover();
        }
    }

    public synchronized void limpar() {
        muros.clear();
        ticks = 0;
    }

    // Cópia da lista, para a thread de desenho percorrer sem conflito
    public synchronized ArrayList<Muro> getMuros() {
        return new ArrayList<>(muros);
    }

    public synchronized int quantidade() {
        return muros.size();
    }

}
