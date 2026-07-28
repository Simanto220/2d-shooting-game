import java.util.ArrayList;

public class SingleShotStrategy implements WeaponStrategy {
    @Override
    public void shoot(int x, int y, ArrayList<Bullet> bullets) {
        bullets.add(new Bullet(x + 22, y, 0));
    }
}
