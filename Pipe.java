import javax.swing.ImageIcon;
import java.awt.*;

public class Pipe {
    int x, y, width = 60, height;
    boolean passed = false;

    Image img;

    public Pipe(int x, int y, int height, boolean isTop) {
        this.x = x;
        this.y = y;
        this.height = height;

        if (isTop) {
            img = new ImageIcon("toppipe.png").getImage();
        } else {
            img = new ImageIcon("bottompipe.png").getImage();
        }
    }

    public void update(int velocityX) {
        x += velocityX;
    }

    public void draw(Graphics g) {
        g.drawImage(img, x, y, width, height, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}
