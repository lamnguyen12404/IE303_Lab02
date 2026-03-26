import javax.swing.ImageIcon;
import java.awt.*;

public class Bird {
    int x = 50;
    int y = 300;
    int width = 34;
    int height = 24;

    double velocityY = 0;
    double gravity = 0.5;

    Image img;

    public Bird() {
        img = new ImageIcon("flappybird.png").getImage();
    }

    public void update() {
        velocityY += gravity;
        y += velocityY;
    }

    public void jump() {
        velocityY = -8;
    }

    public void draw(Graphics g) {
        g.drawImage(img, x, y, width, height, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}