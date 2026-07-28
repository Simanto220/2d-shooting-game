import java.awt.*;

public abstract class Enemy {
    protected int x, y;
    protected int speed;
    protected Color color;
    protected int width;
    protected int height;
    protected int points;

    public Enemy(int x, int y, int speed, Color color, int width, int height, int points) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.color = color;
        this.width = width;
        this.height = height;
        this.points = points;
    }

    public void move() {
        y = y + speed;
    }

    public void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(x, y, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public int getPoints() {
        return points;
    }
}
