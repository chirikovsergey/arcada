//import javax.swing.*;
//import java.awt.*;
//import java.awt.image.BufferStrategy;

public class Game implements Runnable {
    
    //Ссылка на поток GameLoop
    private Thread loopThread;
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
        loopThread = new Thread(this, "GameLoop");
        loopThread.start();
    }
    
    public void stop() {
        running = false;
        try {
            loopThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }    
}
