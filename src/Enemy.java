import java.awt.*;

public class Enemy {
    private int x, y;
    private int speed;

    public Enemy(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }
    public void move(){
        y = y+speed;
    }
    public void draw(Graphics g){
        g.setColor(Color.RED);
        g.fillRect(x,y,40,20);
    }
    public Rectangle getBounds(){
        return  new Rectangle(x,y,40,20);
    }

}
