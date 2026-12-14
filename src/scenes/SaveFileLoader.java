package scenes;

import main.Game;
import ui.SaveFileManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static main.GameStates.gameState;

/**
 * Save file loader class handles all save file slot rendering.
 */
public class SaveFileLoader extends GameScene implements SceneMethods{
    BufferedImage saveFileBackground;
    private SaveFileManager saveFileManager;
    int saveFileBackgroundWidth;
    int saveFileBackgroundHeight;
    int centerX;
    int centerY;

    /**
     * Load the save file background image
     * @param game - game obj
     */
    public SaveFileLoader(Game game) {
        super(game);
        saveFileBackground = importImg("/load_save_page.png");
    }

    /**
     * Load the save slots and their locations, also initialize the saveFileManager
     */
    public void loadSaveSlots() {
        saveFileBackgroundWidth = saveFileBackground.getWidth() * 6;
        saveFileBackgroundHeight = saveFileBackground.getHeight() * 6;
        centerX = (getGame().getWidth() - saveFileBackgroundWidth) / 2;
        centerY = (getGame().getHeight() - saveFileBackgroundHeight) / 2;
        saveFileManager = new SaveFileManager(getGame(), centerX, centerY, false, false);
    }

    /**
     * Render the save files
     * @param g - graphics object defined by Sami Shaio, Arthur van Hoff
     */
    @Override
    public void render(Graphics g) {
        saveFileManager.render(g);
    }

    /**
     * Handle mouse clicked
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseClicked(int x, int y) {
        saveFileManager.handleMouseClicked(x, y);
    }

    /**
     * Handle mouse moved
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseMoved(int x, int y) {
        saveFileManager.handleMouseMoved(x, y);
    }

    /**
     * Handle keypressed, when the user presses escape, toggle the save files display
     * @param e
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            gameState.toggleSaveFiles();
        }
    }

    /**
     * Import the sprite image using a path
     * @param path - path to image
     * @return - image of the sprite
     */
    @Override
    public BufferedImage importImg(String path) {
        InputStream is = getClass().getResourceAsStream(path);
        try {
            return ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
