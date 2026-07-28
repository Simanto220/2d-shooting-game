import java.awt.*;

public class Bullet {
    private int x, y;
    private int dx;

    public Bullet(int x, int y) {
        this(x, y, 0);
    }

    public Bullet(int x, int y, int dx) {
        this.x = x;
        this.y = y;
        this.dx = dx;
    }

    public void move() {
        y = y - 10;
        x = x + dx;
    }
    public void draw(Graphics g){
        g.setColor(Color.YELLOW);
        g.fillRect(x,y,5,10);
    }
    public int getY(){
        return y;
    }
    public Rectangle getBounds(){
        return  new Rectangle(x,y,5,10);
    }
}
