public class LevelManager {
    private int level = 1;
    private int levelUpTimer = 0;

    public void checkLevelUp(int score) {
        if (score >= level * 100) {
            level++;
            levelUpTimer = 60; // Tick timer (~1 second)
        }
    }

    public int getLevel() {
        return level;
    }

    public int getLevelUpTimer() {
        return levelUpTimer;
    }

    public void decrementTimer() {
        if (levelUpTimer > 0) {
            levelUpTimer--;
        }
    }

    public void reset() {
        level = 1;
        levelUpTimer = 0;
    }
}
