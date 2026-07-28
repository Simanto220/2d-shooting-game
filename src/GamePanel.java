import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private Player player;
    private ArrayList<Bullet> bullets;
    private ArrayList<Enemy> enemies;
    private boolean leftPressed, rightPressed, shootPressed;
    private int shootDelay = 0;
    private Random rand = new Random();
    private boolean gameOver = false;

    // Design Pattern Fields (Observer Pattern)
    private ArrayList<GameObserver> observers;
    private ScoreManager scoreManager;
    private LevelManager levelManager;

    public GamePanel() {
        // Singleton pattern: get width and height from GameSettings
        GameSettings settings = GameSettings.getInstance();
        setPreferredSize(new Dimension(settings.getScreenWidth(), settings.getScreenHeight()));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        // Observer pattern: setup observers
        levelManager = new LevelManager();
        scoreManager = new ScoreManager(levelManager);
        observers = new ArrayList<>();
        observers.add(scoreManager);

        player = new Player(375, 520);
        bullets = new ArrayList<>();
        enemies = new ArrayList<>();
        spawnEnemies();
        timer = new Timer(15, this);
        timer.start();
    }

    public void restartGame() {
        scoreManager.reset();
        levelManager.reset();
        gameOver = false;
        leftPressed = false;
        rightPressed = false;
        shootPressed = false;
        shootDelay = 0;
        bullets.clear();
        enemies.clear();
        player = new Player(375, 520);
        spawnEnemies();
    }

    public void spawnEnemies() {
        int currentLevel = levelManager.getLevel();
        int numEnemies = 7 + currentLevel;
        int enemySpeed = Math.min(currentLevel, 5);
        for (int i = 0; i < numEnemies; i++) {
            int x = rand.nextInt(750);
            // Factory Method pattern: spawn enemies using Factory
            enemies.add(EnemyFactory.createEnemy(x, rand.nextInt(100), enemySpeed, currentLevel));
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        for (Bullet b : bullets)
            b.draw(g);
        for (Enemy e : enemies)
            e.draw(g);

        // Draw Score and Level from managers (Observer Pattern)
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + scoreManager.getScore(), 20, 30);
        g.drawString("Level: " + levelManager.getLevel(), 20, 60);

        // Draw LEVEL UP text in the center
        if (levelManager.getLevelUpTimer() > 0) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("LEVEL UP!", 300, 300);
        }

        // Draw Game Over Screen Overlay
        if (gameOver) {
            GameSettings settings = GameSettings.getInstance();
            g.setColor(new Color(255, 0, 0, 80));
            g.fillRect(0, 0, settings.getScreenWidth(), settings.getScreenHeight());

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 260, 250);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Press ENTER to Restart", 270, 320);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        if (leftPressed) player.moveLeft();
        if (rightPressed) player.moveRight();
        if (shootPressed && shootDelay == 0) {
            // Strategy pattern: delegate bullet creation to player
            player.shoot(bullets);
            shootDelay = 15;
        }
        if (shootDelay > 0) shootDelay--;

        Iterator<Bullet> bulletIter = bullets.iterator();
        while (bulletIter.hasNext()) {
            Bullet b = bulletIter.next();
            b.move();
            if (b.getY() < 0) bulletIter.remove();
        }

        for (Enemy enemy : enemies) {
            enemy.move();
            if (enemy.getBounds().intersects(player.getBounds())) {
                gameOver = true;
            }
        }

        if (gameOver) {
            repaint();
            return;
        }

        Iterator<Enemy> enemyIter = enemies.iterator();
        while (enemyIter.hasNext()) {
            Enemy enemy = enemyIter.next();
            GameSettings settings = GameSettings.getInstance();
            if (enemy.getBounds().y > settings.getScreenHeight()) {
                enemyIter.remove();
                continue;
            }
            for (Bullet b : bullets) {
                if (enemy.getBounds().intersects(b.getBounds())) {
                    enemyIter.remove();
                    bullets.remove(b);
                    // Observer pattern: notify observers of enemy death
                    for (GameObserver observer : observers) {
                        observer.onEnemyDestroyed(enemy.getPoints());
                    }
                    break;
                }
            }
        }

        if (enemies.isEmpty()) {
            spawnEnemies();
        }

        levelManager.decrementTimer();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                restartGame();
            }
            return;
        }
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> leftPressed = true;
            case KeyEvent.VK_RIGHT -> rightPressed = true;
            case KeyEvent.VK_SPACE -> shootPressed = true;

            // Strategy pattern: Switch weapon strategy dynamically at runtime
            case KeyEvent.VK_1 -> player.setWeaponStrategy(new SingleShotStrategy());
            case KeyEvent.VK_2 -> player.setWeaponStrategy(new DoubleShotStrategy());
            case KeyEvent.VK_3 -> player.setWeaponStrategy(new SpreadShotStrategy());
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> leftPressed = false;
            case KeyEvent.VK_RIGHT -> rightPressed = false;
            case KeyEvent.VK_SPACE -> shootPressed = false;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}