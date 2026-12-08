package game;

public class GameThread implements Runnable {

    private final Game game;
    private final int delayMs;

    private volatile boolean running;
    private volatile Thread thread;

    // Construtor
    public GameThread(Game game, int delayMs) {
        this.game = game;
        this.delayMs = delayMs;
    }

    // Inicia a thread do jogo
    public synchronized void start() {

        if (running && thread != null && thread.isAlive()) {
            return;
        }

        running = true;

        thread = new Thread(this, "Snake-GameLoop");

        thread.start();
    }

    // Para a execução da thread
    public synchronized void stop() {

        running = false;

        Thread atual = thread;

        if (atual != null) {
            atual.interrupt();
        }
    }

    // Verifica se a thread está em execução
    public boolean isRunning() {
        return running;
    }

    // Método executado pela thread
    @Override
    public void run() {

        Thread minhaThread = Thread.currentThread();

        while (running && thread == minhaThread) {

            long inicio = System.currentTimeMillis();

            // Executa um ciclo do jogo
            game.tick();

            long decorrido = System.currentTimeMillis() - inicio;

            try {

                // Controla o intervalo entre os movimentos
                Thread.sleep(Math.max(1, delayMs - decorrido));

            } catch (InterruptedException e) {

                if (!running || thread != minhaThread) {
                    break;
                }
            }
        }
    }
}
