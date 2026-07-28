import java.awt.*;

public class Player {
    private int x, y;
    private WeaponStrategy weaponStrategy;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.weaponStrategy = new SingleShotStrategy();
    }

    public void setWeaponStrategy(WeaponStrategy strategy) {
        this.weaponStrategy = strategy;
    }

    public void shoot(java.util.ArrayList<Bullet> bullets) {
        weaponStrategy.shoot(x, y, bullets);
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
