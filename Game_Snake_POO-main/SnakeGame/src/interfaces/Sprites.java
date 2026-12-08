package interfaces;
import javax.imageio.ImageIO;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.geom.AffineTransform;
import java.awt.geom.QuadCurve2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public final class Sprites {
    private Sprites() {
    }

    private static final int CELULA = DrawPanel.CELULA;

    private static final Color COR_CABECA = new Color(21, 101, 192);
    private static final Color COR_RABO = new Color(100, 181, 246);
    private static final Color CONTORNO = new Color(13, 71, 161);

    private static final BufferedImage IMG_RATO = carregar("rato.png");
    private static final BufferedImage IMG_MURO = carregar("muro.png");
    private static final BufferedImage IMG_CABECA = carregar("cabeca.png");
    private static final BufferedImage IMG_CORPO = carregar("corpo.png");

    private static BufferedImage carregar(String nome) {
        try {
            File arquivo = new File(nome);
            return arquivo.exists() ? ImageIO.read(arquivo) : null;
        } catch (Exception e) {
            return null;
        }
    }

    public static void desenharRato(Graphics2D g, int x, int y) {
        int x0 = x * CELULA;
        int y0 = y * CELULA;

        if (IMG_RATO != null) {
            g.drawImage(IMG_RATO, x0, y0, CELULA, CELULA, null);
            return;
        }

        AffineTransform original = g.getTransform();
        g.translate(x0, y0);
        double escala = CELULA / 25.0;
        g.scale(escala, escala);


        g.setColor(new Color(244, 143, 177));
        g.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(new QuadCurve2D.Float(5, 17, -3, 23, 1, 11));

        g.setColor(new Color(150, 150, 165));
        g.fillOval(4, 10, 15, 11);

        g.fillOval(13, 10, 10, 10);

        g.fillOval(12, 6, 8, 8);
        g.setColor(new Color(244, 143, 177));
        g.fillOval(14, 8, 4, 4);

        g.fillOval(21, 14, 3, 3);
        g.setColor(Color.BLACK);
        g.fillOval(18, 13, 2, 2);

        g.setTransform(original);
    }

    public static void desenharMuro(Graphics2D g, int x, int y) {
        desenharMuro(g, x, y, false);
    }

    public static void desenharMuro(Graphics2D g, int x, int y, boolean movel) {
        int px = x * CELULA;
        int py = y * CELULA;
        int c = CELULA;

        if (IMG_MURO != null) {
            g.drawImage(IMG_MURO, px, py, c, c, null);
            return;
        }

        g.setColor(new Color(150, 60, 45));
        g.fillRect(px, py, c, c);
        g.setColor(new Color(220, 200, 190));
        g.setStroke(new BasicStroke(1.5f));
        g.drawLine(px, py + c / 3, px + c, py + c / 3);
        g.drawLine(px, py + 2 * c / 3, px + c, py + 2 * c / 3);
        g.drawLine(px + c / 2, py, px + c / 2, py + c / 3);
        g.drawLine(px + c / 4, py + c / 3, px + c / 4, py + 2 * c / 3);
        g.drawLine(px + 3 * c / 4, py + c / 3, px + 3 * c / 4, py + 2 * c / 3);
        g.drawLine(px + c / 2, py + 2 * c / 3, px + c / 2, py + c);
        g.setColor(new Color(90, 30, 20));
        g.drawRect(px, py, c - 1, c - 1);

        if (movel) {
            g.setColor(Color.WHITE);
            g.fillOval(px + 6, py + 8, 7, 7);
            g.fillOval(px + 17, py + 8, 7, 7);
            g.setColor(Color.BLACK);
            g.fillOval(px + 9, py + 10, 3, 3);
            g.fillOval(px + 18, py + 10, 3, 3);
        }
    }

    public static void desenharCobra(Graphics2D g2, List<Point> corpo) {
        List<Point> cobra = new ArrayList<>(corpo);
        int n = cobra.size();
        if (n == 0) return;

        Point cab = cobra.get(0);
        int dx = 1, dy = 0;
        if (n > 1) {
            dx = Integer.signum(cab.x - cobra.get(1).x);
            dy = Integer.signum(cab.y - cobra.get(1).y);
            if (Math.abs(cab.x - cobra.get(1).x) > 1) dx = -dx;
            if (Math.abs(cab.y - cobra.get(1).y) > 1) dy = -dy;
            if (dx == 0 && dy == 0) dx = 1;
        }
        double px = -dy;
        double py = dx;
        Point c = centro(cab);

        if (IMG_CABECA != null && IMG_CORPO != null) {
            for (int i = n - 1; i > 0; i--) {
                Point p = cobra.get(i);
                g2.drawImage(IMG_CORPO, p.x * CELULA, p.y * CELULA, CELULA, CELULA, null);
            }
            AffineTransform original = g2.getTransform();
            g2.rotate(Math.atan2(dy, dx), c.x, c.y);
            g2.drawImage(IMG_CABECA, c.x - CELULA / 2, c.y - CELULA / 2, CELULA, CELULA, null);
            g2.setTransform(original);
            return;
        }

        float base = CELULA * 0.78f;

        for (int passo = 0; passo < 2; passo++) {
            for (int i = n - 1; i > 0; i--) {
                Point a = cobra.get(i);
                Point b = cobra.get(i - 1);
                if (!vizinhos(a, b)) continue;
                float t = i / (float) Math.max(1, n - 1);
                float largura = base * (1f - 0.35f * t);
                g2.setStroke(new BasicStroke(passo == 0 ? largura + 4 : largura,
                        BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.setColor(passo == 0 ? CONTORNO : mistura(COR_CABECA, COR_RABO, t));
                Point ca = centro(a);
                Point cb = centro(b);
                g2.drawLine(ca.x, ca.y, cb.x, cb.y);
            }
        }

        g2.setColor(new Color(187, 222, 251, 150));
        for (int i = 1; i < n; i += 2) {
            Point m = centro(cobra.get(i));
            g2.fillOval(m.x - 4, m.y - 4, 8, 8);
        }


        g2.setColor(new Color(229, 57, 53));
        g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        int x1 = c.x + (int) (dx * CELULA * 0.45);
        int y1 = c.y + (int) (dy * CELULA * 0.45);
        int x2 = c.x + (int) (dx * CELULA * 0.80);
        int y2 = c.y + (int) (dy * CELULA * 0.80);
        g2.drawLine(x1, y1, x2, y2);
        g2.drawLine(x2, y2, x2 + (int) (dx * 4 + px * 4), y2 + (int) (dy * 4 + py * 4));
        g2.drawLine(x2, y2, x2 + (int) (dx * 4 - px * 4), y2 + (int) (dy * 4 - py * 4));


        int r = (int) (CELULA * 0.52);
        g2.setColor(CONTORNO);
        g2.fillOval(c.x - r - 2, c.y - r - 2, 2 * r + 4, 2 * r + 4);
        g2.setColor(COR_CABECA);
        g2.fillOval(c.x - r, c.y - r, 2 * r, 2 * r);

        for (int lado = -1; lado <= 1; lado += 2) {
            int ex = c.x + (int) (dx * CELULA * 0.12 + px * lado * CELULA * 0.22);
            int ey = c.y + (int) (dy * CELULA * 0.12 + py * lado * CELULA * 0.22);
            g2.setColor(Color.WHITE);
            g2.fillOval(ex - 5, ey - 5, 10, 10);
            g2.setColor(Color.BLACK);
            g2.fillOval(ex - 2 + dx * 2, ey - 2 + dy * 2, 5, 5);
        }
    }

    private static Point centro(Point p) {
        return new Point(p.x * CELULA + CELULA / 2, p.y * CELULA + CELULA / 2);
    }

    private static boolean vizinhos(Point a, Point b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y) == 1;
    }

    private static Color mistura(Color a, Color b, float t) {
        int r = (int) (a.getRed() + (b.getRed() - a.getRed()) * t);
        int g = (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t);
        int bl = (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t);
        return new Color(r, g, bl);
    }
}
