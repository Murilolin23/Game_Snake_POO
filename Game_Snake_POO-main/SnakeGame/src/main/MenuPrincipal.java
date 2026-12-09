
package main;

import game.Game;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        super("Snake Game");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 430);
        setResizable(false);
        setLocationRelativeTo(null);

        montarMenu();
    }

    private void montarMenu() {

        JPanel painel = new JPanel();

        painel.setBackground(new Color(30, 35, 43));
        painel.setBorder(
                BorderFactory.createEmptyBorder(35, 40, 30, 40)
        );

        painel.setLayout(
                new BoxLayout(painel, BoxLayout.Y_AXIS)
        );

        setContentPane(painel);

        // Titulo
        JLabel titulo = new JLabel("SNAKE GAME");

        titulo.setFont(
                new Font("SansSerif", Font.BOLD, 38)
        );

        titulo.setForeground(new Color(139, 195, 74));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        painel.add(titulo);

        painel.add(Box.createVerticalStrut(8));

        // Subtitulo
        JLabel subtitulo = new JLabel("Jogo da Cobrinha");

        subtitulo.setFont(
                new Font("SansSerif", Font.PLAIN, 16)
        );

        subtitulo.setForeground(Color.WHITE);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        painel.add(subtitulo);

        painel.add(Box.createVerticalStrut(40));

        // Botao jogar
        JButton jogar = criarBotao(
                "JOGAR",
                new Color(76, 175, 80)
        );

        jogar.addActionListener(e -> iniciarJogo());

        painel.add(jogar);

        painel.add(Box.createVerticalStrut(15));

        // Botao instrucoes
        JButton instrucoes = criarBotao(
                "COMO JOGAR",
                new Color(55, 110, 160)
        );

        instrucoes.addActionListener(
                e -> mostrarInstrucoes()
        );

        painel.add(instrucoes);

        painel.add(Box.createVerticalStrut(15));

        // Botao sair
        JButton sair = criarBotao(
                "SAIR",
                new Color(190, 60, 60)
        );

        sair.addActionListener(e -> System.exit(0));

        painel.add(sair);

        painel.add(Box.createVerticalStrut(30));

        // Rodape
        JLabel rodape = new JLabel(
                "Use as setas ou WASD para movimentar"
        );

        rodape.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        rodape.setForeground(Color.LIGHT_GRAY);
        rodape.setAlignmentX(Component.CENTER_ALIGNMENT);

        painel.add(rodape);
    }

    // Criacao dos botoes
    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(
                new Font("SansSerif", Font.BOLD, 16)
        );

        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setPreferredSize(new Dimension(260, 48));
        botao.setMaximumSize(new Dimension(260, 48));

        botao.setAlignmentX(Component.CENTER_ALIGNMENT);

        return botao;
    }

    // Inicia o jogo
    private void iniciarJogo() {

        dispose();

        Game jogo = new Game();

        jogo.iniciar();
    }

    // Mostra as instrucoes
    private void mostrarInstrucoes() {

        JOptionPane.showMessageDialog(
                this,

                "Movimente a cobra usando as setas ou WASD.\n\n" +
                        "Coma os ratos para ganhar 10 pontos.\n\n" +
                        "Evite colidir com o proprio corpo e com os muros.\n\n" +
                        "Apos perder, pressione R para reiniciar.\n\n" +
                        "Pressione P ou ESC para pausar.",

                "Como jogar",

                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
