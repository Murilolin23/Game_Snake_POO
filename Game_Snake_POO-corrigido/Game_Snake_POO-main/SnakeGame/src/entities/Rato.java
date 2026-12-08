package entities;

import interfaces.Movable;

import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.function.BiPredicate;

import interfaces.Sprites;

// O "ouro" do jogo (no lugar da maçã): foge pelo mapa em passos aleatórios.
// Quando a cobra o come, ele reaparece em outra célula livre.
public class Rato extends Entity implements Movable {

    private static final int[][] DIRECOES = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    private final Random random = new Random();
    private final int colunas;
    private final int linhas;
    // Diz se uma célula (x, y) está livre para o rato entrar; definido por quem controla o jogo
    private BiPredicate<Integer, Integer> celulaLivre;

    // Nasce numa célula qualquer que não esteja ocupada pela cobra
    public Rato(int colunas, int linhas, Snake snake) {
        super(-1, -1);
        this.colunas = colunas;
        this.linhas = linhas;
        reposicionar(snake);
    }

    public void setCelulaLivre(BiPredicate<Integer, Integer> celulaLivre) {
        this.celulaLivre = celulaLivre;
    }

    // Reaparece numa célula livre qualquer (usa celulaLivre quando definido).
    // Devolve false se não houver nenhuma célula livre.
    public boolean reposicionar() {
        List<int[]> livres = new ArrayList<>();
        for (int cx = 0; cx < colunas; cx++) {
            for (int cy = 0; cy < linhas; cy++) {
                if (celulaLivre == null || celulaLivre.test(cx, cy)) {
                    livres.add(new int[]{cx, cy});
                }
            }
        }
        if (livres.isEmpty()) {
            return false;
        }
        int[] c = livres.get(random.nextInt(livres.size()));
        setPosicao(c[0], c[1]);
        return true;
    }

    // Sobrecarga: reposiciona evitando apenas a cobra
    public boolean reposicionar(Snake snake) {
        BiPredicate<Integer, Integer> anterior = celulaLivre;
        celulaLivre = (cx, cy) -> !snake.ocupa(cx, cy);
        boolean ok = reposicionar();
        celulaLivre = anterior;
        return ok;
    }

    // Tenta as quatro direções em ordem aleatória e anda para a primeira célula livre
    @Override
    public void mover() {
        if (celulaLivre == null) {
            return;
        }
        List<int[]> opcoes = new ArrayList<>(Arrays.asList(DIRECOES));
        Collections.shuffle(opcoes, random);
        for (int[] d : opcoes) {
            if (celulaLivre.test(x + d[0], y + d[1])) {
                x += d[0];
                y += d[1];
                return;
            }
        }
    }

    // Sobrescrita de Desenhavel.desenhar
    @Override
    public void desenhar(Graphics2D g) {
        Sprites.desenharRato(g, x, y);
    }

}
