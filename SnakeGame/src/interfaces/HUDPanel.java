package interfaces;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

/** Painel superior com pontuação e instruções. */
public class HUDPanel extends JPanel {
    private final JLabel pontosLabel = new JLabel("Pontos: 0");
    private final JLabel mensagemLabel = new JLabel("Setas/WASD: mover | P ou ESC: pausar | R: reiniciar");

    public HUDPanel(int largura) {
        setLayout(new BorderLayout());
        setPreferredSize(new java.awt.Dimension(largura, 48));
        setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        setBackground(new Color(31, 39, 50));

        pontosLabel.setForeground(Color.WHITE);
        pontosLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 16));
        mensagemLabel.setForeground(new Color(210, 218, 228));
        mensagemLabel.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 12));

        add(pontosLabel, BorderLayout.WEST);
        add(mensagemLabel, BorderLayout.CENTER);
    }

    public void atualizar(int pontos, boolean gameOver, boolean pausado) {
        pontosLabel.setText("Pontos: " + pontos);
        if (gameOver) {
            mensagemLabel.setText("Fim de jogo! Pressione R para jogar novamente.");
        } else if (pausado) {
            mensagemLabel.setText("Jogo pausado | P ou ESC para voltar");
        } else {
            mensagemLabel.setText("Setas/WASD: mover | P ou ESC: pausar | R: reiniciar");
        }
    }
}
