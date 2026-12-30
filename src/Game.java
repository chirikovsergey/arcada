//import javax.swing.*;
//import java.awt.*;
//import java.awt.image.BufferStrategy;

public class Game implements Runnable {
    
    //Ссылка на поток GameLoop
    private Thread gameLoopThread;

    //Признак работы потока
    private volatile boolean running = true;

    public void run() {
/*
        while (running) {
            update();
            render();
        }
*/
    }

    public void start() {
/*
        canvas = new GameCanvas(WIDTH, HEIGHT);
        input = new InputHandler();
        canvas.addKeyListener(input);

        player = new Player(WIDTH / 2.0 - 20, HEIGHT - 60);

        for (int i = 0; i < 100; i++) {
            stars.add(new Star(random.nextInt(WIDTH), random.nextInt(HEIGHT)));
        }
*/
        // Запускаем поток GameLoop
        gameLoopThread = new Thread(this, "GameLoop");
        gameLoopThread.start();
    }
    
    public void stop() {
        running = false;
        try {
            gameLoopThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }    
}
