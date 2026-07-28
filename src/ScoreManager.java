public class ScoreManager implements GameObserver {
    private int score = 0;
    private final LevelManager levelManager;

    public ScoreManager(LevelManager levelManager) {
        this.levelManager = levelManager;
    }

    @Override
    public void onEnemyDestroyed(int points) {
        score += points;
        levelManager.checkLevelUp(score);
    }

    public int getScore() {
        return score;
    }

    public void reset() {
        score = 0;
    }
}
