import java.util.ArrayList;

public interface WeaponStrategy {
    void shoot(int x, int y, ArrayList<Bullet> bullets);
}
