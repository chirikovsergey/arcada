//import javax.swing.*;
import java.awt.*;
//import java.awt.image.BufferStrategy;

public class Game implements Runnable {
    
    //Ссылка на поток GameLoop
    private Thread gameLoopThread;

    //Признак работы потока
    private volatile boolean running = true;

    //Размеры игорового поля
    private int width = 600;
    private int height = 600;



    public void run() {
        //Находим сколько длится в наносекундах один игровой тик
        final double nsPerTick = 1_000_000_000.0 / 60.0;
        //Запоминаем момент старта в наносекундах
        long lastTime = System.nanoTime();
        //Cколько накопилось «тиков» логики, которые ещё не обработаны
        double delta = 0;
        //Запускаем цик обработки тиков
        while (running) {
            //Запоминаем текущее время в наносекундах
            long now = System.nanoTime();
            //Получаем число тиков
            delta = delta + (now - lastTime) / nsPerTick;
            //Выставляем момент старта на текущее время
            lastTime = now;
            //Обрабатываем каждый тик
            while (delta >= 1) {
                //Обноваляем параметры игровых объектов
                update();
                //Уменьшаем число необработанных тиков
                delta = delta - 1;
            }
            //Перерисовываем канву
            render();
            //Пауза 1 мс
            gameLoopThread.sleep(1);
        }
    }

    public void start() {
        Frame frame = new Frame();
        GameCanvas gameCanvas = new GameCanvas();
        gameCanvas.setSize(width, height);
        frame.add(gameCanvas);
        frame.pack();
        frame.setVisible(true);
/*        
        input = new InputHandler();
        gameCanvas.addKeyListener(input);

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

    
    private void update() {

    }

    private void render() {

    }
}
