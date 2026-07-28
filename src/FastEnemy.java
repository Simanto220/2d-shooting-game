import java.awt.Color;

public class FastEnemy extends Enemy {
    public FastEnemy(int x, int y, int speed) {
        // Green, size 30x15, speed + 2, 20 points
        super(x, y, speed + 2, Color.GREEN, 30, 15, 20);
    }
}
