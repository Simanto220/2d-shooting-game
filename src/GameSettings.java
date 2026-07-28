public class GameSettings {
    private static GameSettings instance;
    
    private final int screenWidth = 800;
    private final int screenHeight = 600;
    private boolean soundEnabled = true;

    private GameSettings() {}

    public static synchronized GameSettings getInstance() {
        if (instance == null) {
            instance = new GameSettings();
        }
        return instance;
    }

    public int getScreenWidth() { return screenWidth; }
    public int getScreenHeight() { return screenHeight; }
    public boolean isSoundEnabled() { return soundEnabled; }
    public void setSoundEnabled(boolean soundEnabled) { this.soundEnabled = soundEnabled; }
}
