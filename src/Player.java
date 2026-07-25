import java.awt.*;

public class Player {
    private int x,y;
    public  Player(int x, int y){
        this.x=x;
        this.y=y;
    }
    public void moveLeft(){
        if(x>0)
            x-=5;

    }
    public void moveRight(){
        if(x<750)
            x=x+5;
    }
    public void draw(Graphics g){
        g.setColor(Color.CYAN);
        g.fillRect(x,y,50,20);
    }
    public int getX(){
        return x;
    }
    public int getY(){
        return  y;
    }
    public Rectangle getBounds(){
        return new Rectangle(x, y, 50, 20);
    }
}
