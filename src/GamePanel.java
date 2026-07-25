import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
     Timer timer;
    Player player;
     ArrayList<Bullet> bullets;
    ArrayList<Enemy> enemies;
    boolean leftPressed, rightPressed, shootPressed;
    int shootDelay=0;
    Random rand = new Random();
    int score = 0;
    int level = 1;
    int levelUpTimer = 0;
    boolean gameOver = false;

    public void restartGame() {
        score = 0;
        level = 1;
        levelUpTimer = 0;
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


    public GamePanel() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        player = new Player(375,520);
        bullets = new ArrayList<>();
        enemies = new ArrayList<>();
        spawnEnemies();
        timer = new Timer(15, this);
        timer.start();
    }

    public void spawnEnemies() {
        int numEnemies = 7 + level;
        int enemySpeed = Math.min(level, 5);
        for (int i = 0; i < numEnemies; i++) {
            int x = rand.nextInt(750);
            enemies.add(new Enemy(x, rand.nextInt(100), enemySpeed));
        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        for (Bullet b : bullets)
            b.draw(g);
        for (Enemy e : enemies)
            e.draw(g);

        // Draw Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 30);
        g.drawString("Level: " + level, 20, 60);

        // Draw LEVEL UP text in the center
        if (levelUpTimer > 0) {
            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("LEVEL UP!", 300, 300);
        }

        // Draw Game Over Screen Overlay
        if (gameOver) {
            g.setColor(new Color(255, 0, 0, 80));
            g.fillRect(0, 0, 800, 600);

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", 260, 250);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Press ENTER to Restart", 270, 320);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        if (leftPressed) player.moveLeft();
        if (rightPressed) player.moveRight();
        if(shootPressed && shootDelay==0) {
            bullets.add(new Bullet(player.getX() + 22, player.getY()));
            shootDelay = 15;
        }
        if(shootDelay > 0) shootDelay--;

        Iterator<Bullet> bulletIter = bullets.iterator();
        while (bulletIter.hasNext()) {
            Bullet b = bulletIter.next();
            b.move();
            if (b.getY() < 0) bulletIter.remove();

        }
        for(Enemy enemy : enemies) {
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
            if (enemy.getBounds().y > 600) {
                enemyIter.remove();
                continue;
            }
            for (Bullet b : bullets) {
                if (enemy.getBounds().intersects(b.getBounds())) {
                    enemyIter.remove();
                    bullets.remove(b);
                    score += 10;
                    if (score >= level * 100) {
                        level++;
                        levelUpTimer = 60;
                    }
                    break;
                }
            }
        }
        if (enemies.isEmpty()) {
            spawnEnemies();
        }
        if (levelUpTimer > 0) {
            levelUpTimer--;
        }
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