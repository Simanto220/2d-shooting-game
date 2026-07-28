import java.util.Random;

public class EnemyFactory {
    private static final Random rand = new Random();

    public static Enemy createEnemy(int x, int y, int baseSpeed, int level) {
        int choice = rand.nextInt(10);
        // BossEnemy spawns in Level 3+ (20% chance)
        if (level >= 3 && choice < 2) {
            return new BossEnemy(x, y, baseSpeed);
        }
        // FastEnemy spawns in Level 2+ (30% chance)
        else if (level >= 2 && choice < 5) {
            return new FastEnemy(x, y, baseSpeed);
        }
        // BasicEnemy is the default (always spawns in Level 1)
        else {
            return new BasicEnemy(x, y, baseSpeed);
        }
    }
}
