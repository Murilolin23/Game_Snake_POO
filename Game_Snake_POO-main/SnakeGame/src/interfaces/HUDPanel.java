package interfaces;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;

public class HUDPanel extends JPanel {
    private final JLabel pontos = new JLabel("Pontos: 0");
    private final JLabel mensagem = new JLabel(" ", SwingConstants.RIGHT);

    public HUDPanel(int largura) {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(largura, 40));
        setBackground(new Color(30, 35, 43));
        setBorder(BorderFactory.createEmptyBorder(0, 14, 0, 14));

        Font fonte = new Font("SansSerif", Font.BOLD, 16);
        pontos.setFont(fonte);
        pontos.setForeground(Color.WHITE);
        mensagem.setFont(fonte);
        mensagem.setForeground(new Color(255, 213, 79));

        add(pontos, BorderLayout.WEST);
        add(mensagem, BorderLayout.EAST);
    }

    public void setPontos(int valor) {
        SwingUtilities.invokeLater(() -> pontos.setText("Pontos: " + valor));
    }

    public void setMensagem() {
        setMensagem(null);
    }

    public void setMensagem(String texto) {
        String t = (texto == null || texto.isEmpty()) ? " " : texto;
        SwingUtilities.invokeLater(() -> mensagem.setText(t));
    }
}
