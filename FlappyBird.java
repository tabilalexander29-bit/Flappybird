import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    int birdX = 150;
    int birdY = 900;
    int birdSize = 60;
    int velocity = 0;

    int pipeX = 500;
    int pipeWidth = 70;
    int pipeGap = 150;

    int topPipeHeight;

    int score = 0;
    boolean gameOver = false;

    Timer timer;
    Random random = new Random();

    public FlappyBird() {
        setFocusable(true);
        addKeyListener(this);

        generatePipe();

        timer = new Timer(20, this);
        timer.start();
    }

    // Generate a random pipe height
    public void generatePipe() {
        topPipeHeight = 80 + random.nextInt(250);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Sky
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, birdSize, birdSize);

        // Pipes
        g.setColor(Color.GREEN);

        // Top pipe
        g.fillRect(pipeX, 0, pipeWidth, topPipeHeight);

        // Bottom pipe
        int bottomPipeY = topPipeHeight + pipeGap;
        g.fillRect(
            pipeX,
            bottomPipeY,
            pipeWidth,
            getHeight() - bottomPipeY
        );

        // Score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 25));
        g.drawString("Score: " + score, 20, 40);

        // Game Over
        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 140, 250);

            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to restart", 145, 290);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            // Gravity
            velocity += 1;
            birdY += velocity;

            // Move pipe
            pipeX -= 4;

            // Pipe reached the left side
            if (pipeX + pipeWidth < 0) {
                pipeX = getWidth();
                generatePipe();
                score++;
            }

            // Collision with pipes
            Rectangle bird = new Rectangle(
                birdX,
                birdY,
                birdSize,
                birdSize
            );

            Rectangle topPipe = new Rectangle(
                pipeX,
                0,
                pipeWidth,
                topPipeHeight
            );

            Rectangle bottomPipe = new Rectangle(
                pipeX,
                topPipeHeight + pipeGap,
                pipeWidth,
                getHeight()
            );

            if (bird.intersects(topPipe) ||
                bird.intersects(bottomPipe)) {
                gameOver = true;
            }

            // Hit top or bottom of screen
            if (birdY < 0 || birdY + birdSize > getHeight()) {
                gameOver = true;
            }

        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        // Flap
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {

            if (gameOver) {

                // Restart game
                birdY = 250;
                velocity = 0;
                pipeX = getWidth();
                score = 0;
                gameOver = false;

                generatePipe();

            } else {

                // Jump
                velocity = -10;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Flappy Bird");

        FlappyBird game = new FlappyBird();

        frame.add(game);

        frame.setSize(500, 600);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setResizable(false);

        frame.setVisible(true);

        game.requestFocusInWindow();
    }
}