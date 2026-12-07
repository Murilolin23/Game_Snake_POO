package game;

public class Game {

    public static final int COLUNAS = 24;
    public static final int LINHAS = 24;

    private static final int INTERVALO_MS = 140;

    private final MainFramePanel janela;

    private final CollisionManager collisions =
        new CollisionManager();

    private final GameThread gameThread;

    private Snake snake;
    private Apple apple;

    private int pontos;
    private volatile boolean gameOver;
}
