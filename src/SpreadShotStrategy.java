import java.util.ArrayList;

public class SpreadShotStrategy implements WeaponStrategy {
    @Override
    public void shoot(int x, int y, ArrayList<Bullet> bullets) {
        bullets.add(new Bullet(x + 22, y, 0));   // straight
        bullets.add(new Bullet(x + 22, y, -3));  // angled left
        bullets.add(new Bullet(x + 22, y, 3));   // angled right
    }
}
