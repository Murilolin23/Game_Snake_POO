package interfaces;

import entities.Desenhavel;
import game.Game;
import input.GameKeyHandler;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.BorderFactory;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowEvent;
import java.util.List;

/** Janela principal e menu simples de pausa. */
public class MainFramePanel extends JFrame {
    private static final String TELA_JOGO = "jogo";
    private static final String TELA_PAUSA = "pausa";

    private final DrawPanel drawPanel;
    private final HUDPanel hud;
    private final JPanel telas;
    private final CardLayout cardLayout;
    private final Game game;

    public MainFramePanel(int colunas, int linhas, Game game, GameKeyHandler teclado) {
        super("Snake Game - POO");
        this.game = game;
        drawPanel = new DrawPanel(colunas, linhas);
        hud = new HUDPanel(colunas * DrawPanel.CELULA);
        cardLayout = new CardLayout();
        telas = new JPanel(cardLayout);

        drawPanel.addKeyListener(teclado);
        configurarAtalhosDePausa();
        telas.add(drawPanel, TELA_JOGO);
        telas.add(criarMenuPausa(colunas, linhas), TELA_PAUSA);

        setLayout(new BorderLayout());
        add(hud, BorderLayout.NORTH);
        add(telas, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);

    }

    /** Atalhos globais: continuam funcionando mesmo quando o menu está aberto. */
    private void configurarAtalhosDePausa() {
        InputMap input = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actions = getRootPane().getActionMap();

        input.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, 0), "alternarPausa");
        input.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "alternarPausa");
        actions.put("alternarPausa", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                game.alternarPausa();
                atualizar(game.getEntidades(), game.getPontos(), game.isGameOver(), game.isPausado());
                if (!game.isPausado()) {
                    SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
                }
            }
        });
    }

    private JPanel criarMenuPausa(int colunas, int linhas) {
        JPanel painel = new JPanel(new GridBagLayout());
        painel.setPreferredSize(new Dimension(colunas * DrawPanel.CELULA, linhas * DrawPanel.CELULA));
        painel.setBackground(new Color(22, 27, 35));

        JPanel caixa = new JPanel();
        caixa.setLayout(new javax.swing.BoxLayout(caixa, javax.swing.BoxLayout.Y_AXIS));
        caixa.setBackground(new Color(31, 39, 50));
        caixa.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(83, 105, 132), 2),
                BorderFactory.createEmptyBorder(24, 42, 24, 42)));

        JLabel titulo = new JLabel("JOGO PAUSADO");
        titulo.setAlignmentX(CENTER_ALIGNMENT);
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 25));

        JLabel dica = new JLabel("A partida está pausada");
        dica.setAlignmentX(CENTER_ALIGNMENT);
        dica.setForeground(new Color(195, 205, 218));
        dica.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));

        JButton continuar = criarBotao("Continuar");
        continuar.addActionListener(e -> {
            game.continuar();
            atualizar(game.getEntidades(), game.getPontos(), game.isGameOver(), game.isPausado());
            SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
        });

        JButton reiniciar = criarBotao("Reiniciar partida");
        reiniciar.addActionListener(e -> {
            game.reiniciar();
            atualizar(game.getEntidades(), game.getPontos(), game.isGameOver(), game.isPausado());
            SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
        });

        JButton sair = criarBotao("Sair do jogo");
        sair.addActionListener(e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));

        caixa.add(titulo);
        caixa.add(javax.swing.Box.createVerticalStrut(8));
        caixa.add(dica);
        caixa.add(javax.swing.Box.createVerticalStrut(24));
        caixa.add(continuar);
        caixa.add(javax.swing.Box.createVerticalStrut(10));
        caixa.add(reiniciar);
        caixa.add(javax.swing.Box.createVerticalStrut(10));
        caixa.add(sair);

        painel.add(caixa, new GridBagConstraints());
        return painel;
    }

    private JButton criarBotao(String texto) {
        JButton botao = new JButton(texto);
        botao.setAlignmentX(CENTER_ALIGNMENT);
        botao.setFocusPainted(false);
        botao.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
        botao.setForeground(Color.WHITE);
        botao.setBackground(new Color(54, 88, 125));
        botao.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        botao.setMaximumSize(new Dimension(220, 42));
        botao.setPreferredSize(new Dimension(220, 42));
        return botao;
    }

    public void atualizar(List<? extends Desenhavel> entidades, int pontos,
                          boolean gameOver, boolean pausado) {
        drawPanel.setEntidades(entidades);
        hud.atualizar(pontos, gameOver, pausado);

        if (pausado) {
            cardLayout.show(telas, TELA_PAUSA);
        } else {
            cardLayout.show(telas, TELA_JOGO);
        }
    }

    @Override
    public void setVisible(boolean visivel) {
        super.setVisible(visivel);
        if (visivel) {
            SwingUtilities.invokeLater(drawPanel::requestFocusInWindow);
        }
    }
}
