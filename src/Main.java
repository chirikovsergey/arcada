import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferStrategy;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Canvas в main");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setIgnoreRepaint(true);
    }
}