package main;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import entity.Player;
import tile.TileManager;

/**
 * 
 * GamePanel
 * This class will work as the game's screen.
 */
public class GamePanel extends JPanel implements Runnable { // implement Runnable to run Thread
    // decide screen settings
    final int originalTileSize = 16;    // 16x16 tile, will serve as the default size for characters, NPCs, map tiles, and etc.
    public final int scale = 3;    // scale the originalTileSize as it will look tiny on monitors with higher resolutions

    public final int tileSize = originalTileSize * scale;  // Actual Tile Size: 48*48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = tileSize * maxScreenCol;    // Screen Width: 768 pixels
    public final int screenHeight = tileSize * maxScreenRow;   // Screen Height: 576 pixels

    // world settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int maxWorldWidth = tileSize * maxWorldCol;
    public final int maxWorldHeight = tileSize * maxWorldRow;

    // FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;  // create a game clock
    public Player player = new Player(this, keyH);
    TileManager tileManager = new TileManager(this);
    public CollissionChecker cChecker = new CollissionChecker(this);

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);  
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void startGameThread() {
        gameThread = new Thread(this);  // this = the class
        gameThread.start();
    }

    // Delta Game Loop Method
    @Override 
    public void run() {
        double drawInterval = 1000000000/FPS;   // draw the screen every 0.016 seconds
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;
        
        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                // UPDATE: update information
                update();
                
                // DRAW: draw the screen with the updated information
                repaint();  
                delta--;
            }
        }
    }

    public void update() {
        player.update();
    }

    // Graphics class has many functions to draw objects on the screen.
    public void paintComponent(Graphics g) {  // built-in method
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        tileManager.draw(g2);
        player.draw(g2);
        g2.dispose();   // release resources done
    }
}
