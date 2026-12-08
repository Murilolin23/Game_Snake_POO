package interfaces;

import javax.swing.JFrame;
import java.awt.BorderLayout;
import java.awt.event.KeyListener;
import java.util.List;

public class MainFramePanel extends JFrame {
    private final DrawPanel drawPanel;
    private final HUDPanel hud;

    public MainFramePanel(int colunas, int linhas) {
        super("Jogo da Cobrinha");
        drawPanel = new DrawPanel(colunas, linhas);
        hud = new HUDPanel(colunas * DrawPanel.CELULA);

        setLayout(new BorderLayout());
        add(hud, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public MainFramePanel() {
        this(24, 24);
    }

    public void setTeclado(KeyListener teclado) {
        drawPanel.addKeyListener(teclado);
    }

    public void atualizar(List<? extends Desenhavel> entidades, int pontos) {
        drawPanel.setEntidades(entidades);
        hud.setPontos(pontos);
    }

    public void atualizar(List<? extends Desenhavel> entidades) {
        drawPanel.setEntidades(entidades);
    }

    public void mostrarMensagem(String texto) {
        hud.setMensagem(texto);
    }

    public DrawPanel getDrawPanel() {
        return drawPanel;
    }

    public HUDPanel getHud() {
        return hud;
    }

    @Override
    public void setVisible(boolean visivel) {
        super.setVisible(visivel);
        if (visivel) drawPanel.requestFocusInWindow();
    }
}
