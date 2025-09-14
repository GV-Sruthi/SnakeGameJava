import javax.swing.JFrame;

public class SnakeGame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.pack(); // <-- adjusts window size to fit panel

        frame.setVisible(true);
        frame.setLocationRelativeTo(null); // center window
    }
}
