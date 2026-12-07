package entities;

import java.awt.Graphics2D;

/** Contrato para qualquer elemento que possa ser desenhado no tabuleiro. */
public interface Desenhavel {
    void desenhar(Graphics2D g, int tamanhoCelula);
}
