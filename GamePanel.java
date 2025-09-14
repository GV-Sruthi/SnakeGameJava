import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {

    static final int SCREEN_WIDTH = 600;
    static final int SCREEN_HEIGHT = 600;
    static final int UNIT_SIZE = 25;
    static final int DELAY = 150;

    boolean running = true;
    int score = 0;
    char direction = 'R'; // initial direction
    Timer timer;
    Random random;

    ArrayList<Point> snake; // snake body
    int foodX, foodY;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);

        random = new Random();
        setupKeyBindings();

        snake = new ArrayList<>();
        snake.add(new Point(50, 50)); // initial head

        spawnFood();

        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void setupKeyBindings() {
        InputMap im = this.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = this.getActionMap();

        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_LEFT, 0), "left");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_RIGHT, 0), "right");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_UP, 0), "up");
        im.put(KeyStroke.getKeyStroke(KeyEvent.VK_DOWN, 0), "down");

        am.put("left", new AbstractAction() { public void actionPerformed(ActionEvent e) { if(direction != 'R') direction = 'L'; }});
        am.put("right", new AbstractAction() { public void actionPerformed(ActionEvent e) { if(direction != 'L') direction = 'R'; }});
        am.put("up", new AbstractAction() { public void actionPerformed(ActionEvent e) { if(direction != 'D') direction = 'U'; }});
        am.put("down", new AbstractAction() { public void actionPerformed(ActionEvent e) { if(direction != 'U') direction = 'D'; }});
    }

    private void spawnFood() {
        foodX = random.nextInt(SCREEN_WIDTH / UNIT_SIZE) * UNIT_SIZE;
        foodY = random.nextInt(SCREEN_HEIGHT / UNIT_SIZE) * UNIT_SIZE;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (running) {
            // Draw food
            g.setColor(Color.red);
            g.fillOval(foodX, foodY, UNIT_SIZE, UNIT_SIZE);

            // Draw snake
            g.setColor(Color.green);
            for (Point p : snake) {
                g.fillRect(p.x, p.y, UNIT_SIZE, UNIT_SIZE);
            }

            // Draw score
            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("Score: " + score, 10, 25);

        } else {
            // Game Over screen
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", SCREEN_WIDTH / 4, SCREEN_HEIGHT / 2);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Final Score: " + score, SCREEN_WIDTH / 3, SCREEN_HEIGHT / 2 + 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
        }
        repaint();
    }

    private void move() {
        // Move body from tail to head
        for (int i = snake.size() - 1; i > 0; i--) {
            snake.set(i, new Point(snake.get(i - 1)));
        }

        // Move head
        Point head = snake.get(0);
        switch (direction) {
            case 'R': head.x += UNIT_SIZE; break;
            case 'L': head.x -= UNIT_SIZE; break;
            case 'U': head.y -= UNIT_SIZE; break;
            case 'D': head.y += UNIT_SIZE; break;
        }

        // Check edge collision
        if (head.x < 0 || head.x >= SCREEN_WIDTH || head.y < 0 || head.y >= SCREEN_HEIGHT) {
            running = false;
        }

        snake.set(0, head);
    }

    private void checkFood() {
        Point head = snake.get(0);
        if (head.x == foodX && head.y == foodY) {
            score++;
            snake.add(new Point(-UNIT_SIZE, -UNIT_SIZE)); // add new segment off-screen
            spawnFood();
        }
    }
}
