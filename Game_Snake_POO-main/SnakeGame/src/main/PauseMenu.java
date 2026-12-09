
package main;

import game.Game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PauseMenu extends JDialog {

    public PauseMenu(JFrame janelaJogo, Game jogo) {

        super(janelaJogo, "Jogo Pausado", true);

        setSize(380, 350);
        setResizable(false);
        setLocationRelativeTo(janelaJogo);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        JPanel painel = new JPanel();

        painel.setBackground(new Color(30, 35, 43));
        painel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        painel.setLayout(
                new BoxLayout(painel, BoxLayout.Y_AXIS)
        );

        setContentPane(painel);

        // Titulo
        JLabel titulo = new JLabel("JOGO PAUSADO");

        titulo.setFont(
                new Font("SansSerif", Font.BOLD, 28)
        );

        titulo.setForeground(new Color(255, 213, 79));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        painel.add(titulo);

        painel.add(Box.createVerticalStrut(30));

        // Botao continuar
        JButton continuar = criarBotao(
                "CONTINUAR",
                new Color(76, 175, 80)
        );

        continuar.addActionListener(e -> {
            dispose();
            jogo.continuar();
        });

        painel.add(continuar);

        painel.add(Box.createVerticalStrut(15));

        // Botao reiniciar
        JButton reiniciar = criarBotao(
                "REINICIAR",
                new Color(55, 110, 160)
        );

        reiniciar.addActionListener(e -> {
            dispose();
            jogo.reiniciar();
        });

        painel.add(reiniciar);

        painel.add(Box.createVerticalStrut(15));

        // Botao voltar ao menu principal
        JButton menu = criarBotao(
                "MENU PRINCIPAL",
                new Color(190, 60, 60)
        );

        menu.addActionListener(e -> {
            dispose();
            jogo.voltarMenuPrincipal();
        });

        painel.add(menu);

        // Fechar pelo X continua a partida
        addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                dispose();
                jogo.continuar();
            }
        });
    }

    // Criacao dos botoes
    private JButton criarBotao(String texto, Color cor) {

        JButton botao = new JButton(texto);

        botao.setFont(
                new Font("SansSerif", Font.BOLD, 15)
        );

        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);

        botao.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        botao.setPreferredSize(new Dimension(260, 45));
        botao.setMaximumSize(new Dimension(260, 45));

        botao.setAlignmentX(Component.CENTER_ALIGNMENT);

        return botao;
    }
}
