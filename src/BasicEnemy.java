import java.awt.Color;

public class BasicEnemy extends Enemy {
    public BasicEnemy(int x, int y, int speed) {
        // Red, size 40x20, 10 points
        super(x, y, speed, Color.RED, 40, 20, 10);
    }
}
