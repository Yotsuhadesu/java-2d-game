import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Dimension;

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

    Thread gameThread;  // create a game clock

    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.BLACK);
        this.setDoubleBuffered(true);  
    }

    public void startGameThread() {
        gameThread = new Thread(this);  // this = the class
        gameThread.start();
    }

    @Override 
    public void run() {

    }
}
