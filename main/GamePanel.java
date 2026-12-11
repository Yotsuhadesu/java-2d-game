import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 * 
 * GamePanel
 * This class will work as the game's screen.
 */
public class GamePanel extends JPanel implements Runnable { // implement Runnable to run Thread
    // decide screen settings
    final int originalTileSize = 16;    // 16x16 tile, will serve as the default size for characters, NPCs, map tiles, and etc.
    final int scale = 3;    // scale the originalTileSize as it will look tiny on monitors with higher resolutions

    final int tileSize = originalTileSize * scale;  // Actual Tile Size: 48*48
    final int maxScreenCol = 16;
    final int maxScreenRow = 12;
    final int screenWidth = tileSize * maxScreenCol;    // Screen Width: 768 pixels
    final int screenHeight = tileSize * maxScreenRow;   // Screen Height: 576 pixels

    // FPS
    int FPS = 60;

    KeyHandler keyH = new KeyHandler();
    Thread gameThread;  // create a game clock

    // Player's default position
    int playerX = 100;
    int playerY = 100;
    int playerSpeed = 4; 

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

    /*
    Sleep Game Loop Method
    @Override 
    public void run() {
        double drawInterval = 1000000000/FPS;   // draw the screen every 0.016 seconds
        double nextDrawTime = System.nanoTime() + drawInterval;

        while (gameThread != null) {
            // UPDATE: update information
            update();

            // DRAW: draw the screen with the updated information
            repaint();  

            try {
                double remainingTime = nextDrawTime - System.nanoTime();
                remainingTime = remainingTime / 1000000;

                if (remainingTime < 0) {
                    remainingTime = 0;
                }

                Thread.sleep((long) remainingTime);

                nextDrawTime += drawInterval;
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
     */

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
        // Upper left corner is X: 0, Y: 0
        if (keyH.upPressed == true) {
            playerY -= playerSpeed;
        }
        if (keyH.downPressed == true) {
            playerY += playerSpeed;
        }
        if (keyH.leftPressed == true) {
            playerX -= playerSpeed;
        }
        if (keyH.rightPressed == true) {
            playerX += playerSpeed;
        }
    }

    // Graphics class has many functions to draw objects on the screen.
    public void paintComponent(Graphics g) {  // built-in method
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.white);
        g2.fillRect(playerX, playerY, tileSize, tileSize);    // draws a rectangle and fills it with a specified color
        g2.dispose();   // release resources done
    }
}
