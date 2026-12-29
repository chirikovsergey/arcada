import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;

public class Main {
    public static void main(String[] args) {

        //Объявляем глобальный обработчик необработанных исключений для всех потоков в JVM
        Thread.setDefaultUncaughtExceptionHandler((t, e) -> {
            System.err.println("Fatal error in " + t.getName() + ": " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        });

        //Создаём экземпляр класса Game
        Game game = new Game();

        //Специальный поток, запускаемый автоматически при завершении работы JVM
        Runtime.getRuntime().addShutdownHook(new Thread(game::stop, "ShutdownHook"));
        
        //Запускаем игру
        game.start();
    }
}