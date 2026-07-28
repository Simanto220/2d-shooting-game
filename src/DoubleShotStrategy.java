import java.util.ArrayList;

public class DoubleShotStrategy implements WeaponStrategy {
    @Override
    public void shoot(int x, int y, ArrayList<Bullet> bullets) {
        bullets.add(new Bullet(x + 10, y, 0));
        bullets.add(new Bullet(x + 35, y, 0));
    }
}
