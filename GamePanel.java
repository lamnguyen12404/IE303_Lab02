import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.Timer;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    int width = 360;
    int height = 640;

    Bird bird;
    ArrayList<Pipe> pipes;

    int pipeGap = 150;
    int pipeVelocityX = -4;

    Timer gameLoop;
    Timer pipeTimer;

    Random random = new Random();

    boolean gameOver = false;
    int score = 0;

    Image bg;

    public GamePanel() {
        setPreferredSize(new Dimension(width, height));
        setFocusable(true);
        addKeyListener(this);

        bg = new ImageIcon("flappybirdbg.png").getImage();

        bird = new Bird();
        pipes = new ArrayList<>();

        gameLoop = new Timer(16, this);
        gameLoop.start();

        pipeTimer = new Timer(1500, e -> placePipes());
        pipeTimer.start();
    }

    void placePipes() {
        int pipeHeight = 50 + random.nextInt(300);

        pipes.add(new Pipe(width, 0, pipeHeight, true));
        pipes.add(new Pipe(width, pipeHeight + pipeGap, height, false));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.drawImage(bg, 0, 0, width, height, null);

        // Bird
        bird.draw(g);

        // Pipes
        for (Pipe p : pipes) {
            p.draw(g);
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);

        // Game over
        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("GAME OVER", 80, 300);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press SPACE to restart", 60, 340);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            updateGame();
        }
        repaint();
    }

    void updateGame() {
        bird.update();

        for (Pipe p : pipes) {
            p.update(pipeVelocityX);

            if (!p.passed && p.x + p.width < bird.x) {
                p.passed = true;
                score++;
            }

            if (bird.getBounds().intersects(p.getBounds())) {
                gameOver = true;
            }
        }

        if (bird.y > height) {
            gameOver = true;
        }
    }

    void resetGame() {
        bird = new Bird();
        pipes.clear();
        score = 0;
        gameOver = false;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (gameOver) {
                resetGame();
            }
            bird.jump();
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}