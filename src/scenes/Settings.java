package scenes;

import main.Game;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * Note: This class is unimplemented at this time
 */
public class Settings extends GameScene implements SceneMethods {
    /**
     * Game scene to represent the settings screen. This is currently unused and just contains the loadScreen.
     * In the future this will allow configurable settings such as screen size, full-screen and potentially more.
     */
    private BufferedImage img;


    /**
     * Constructor for settings scene which references the class and imports the image to be displayed.
     * @param game - game class to be referenced by this class
     */
    public Settings(Game game) {
        super(game);
    }

    /**
     * Overrides the rendering method to draw the image using a multiplier of 6 for a 1920x1080 screen size.
     * @param g - graphics object defined by Sami Shaio, Arthur van Hoff
     */
    @Override
    public void render(Graphics g) {
        int newWidth = (img.getWidth() * 6); // zoom x6 because pixels are 320x180
        int newHeight = (img.getHeight() * 6); // zoom x6

        g.drawImage(img, 0, 0, newWidth, newHeight, null);
    }

    /**
     * Imports the sprite image to be displayed on screen
     * @param path - string path of image to render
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

    @Override
    public void mouseClicked(int x, int y) {

    }

    @Override
    public void mouseMoved(int x, int y) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

    }


    /**
     * Getter for the image to be used in testing
     */
    BufferedImage getImg() {
        return img;
    }
}
