import java.awt.Color;

public class BossEnemy extends Enemy {
    public BossEnemy(int x, int y, int speed) {
        // Magenta, size 80x40, slower speed, 50 points
        super(x, y, Math.max(1, speed - 1), Color.MAGENTA, 80, 40, 50);
    }
}
