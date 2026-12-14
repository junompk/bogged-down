package scenes;

import main.Game;
import helpers.LoadSave;
import ui.Button;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static main.GameStates.*;


/**
 * This class is the initial screen shown to players and includes buttons to interact with. The buttons displayed
 * on the menu change the state of the game.
 */
public class Menu extends GameScene implements SceneMethods {

    BufferedImage loadScreen;
    private Button bNew;
    private Button bPlaying;
    private Button bSettings;

    /**
     * The constructor for menu which imports the background image and initializes the buttons.
     * @param game - game object to render to
     */
    public Menu(Game game) {
        super(game);
        loadScreen = importImg("/loadScreen.png");
        initButtons();
    }

    /**
     * Initialize the buttons displayed on the menu, these buttons are given coordinates to their location to be
     * displayed on screen.
     * The way this is written is not the best, as I have to determine exactly where the buttons are located since
     * I cannot use the game.getWidth() function due to order or rendering. This will be refactored in the future
     * to require less hardcoding.
     */
    private void initButtons() {
        bNew = new Button(
                "/buttons/button_new",
                480,
                850
        );
        bPlaying = new Button(
                "/buttons/button_continue",
                900,
                850
        );
        bSettings = new Button(
                "/buttons/button_settings",
                1400,
                850
        );
    }

    /**
     * Override render to zoom in and render the width and height of displayed sprites. First the background is
     * displayed and then the buttons on top of the sprite. These sprites are zoomed in
     * by a factor of 6 because the maximum size of sprite I created was 320x180 and my game supports screen size
     * 1920x1080. In the future I'd like to make the screen size configurable in settings screen.
     * @param g - graphics object defined by Sami Shaio, Arthur van Hoff
     */
    @Override
    public void render(Graphics g) {
        int newWidth = (loadScreen.getWidth() * 6); // zoom x6 because pixels are 320x180
        int newHeight = (loadScreen.getHeight() * 6); // zoom x6
        g.drawImage(loadScreen, 0, 0, newWidth, newHeight, null);
        drawButtons(g);

        if(gameState.isSaveFilesOpen()) {
            getGame().getSaveFileLoader().render(g);
        }
    }

    /**
     * Override mouse clicked event to change the state of the game if selecting within the bounds of specific buttons.
     * @param x - x coordinate of button click
     * @param y - y coordinate of button click
     */
    @Override
    public void mouseClicked(int x, int y) {
        if(bPlaying.getBounds().contains(x, y)) {
            bPlaying.setMouseOver(false);
            getGame().initInventory();
            getGame().initSaveFileLoader();
            gameState.toggleSaveFiles();
        }
        if(bNew.getBounds().contains(x, y)) {
            bNew.setMouseOver(false);
            getGame().initInventory();
            getGame().initSaveFileLoader();
            LoadSave.CreateGameSave("temp");
            SetGameState(PLAYING);
        }
    }

    /**
     * Override mouse moved event to change the button colors (using a different sprite) when a user hovers over
     * a button. This gives the user feedback on which button can be selected.
     * @param x - x coordinate of mouse
     * @param y - y coordinate of mouse
     */
    @Override
    public void mouseMoved(int x, int y) {
        bPlaying.setMouseOver(false);
        bSettings.setMouseOver(false);
        bNew.setMouseOver(false);

        if(bNew.getBounds().contains(x, y)) {
            bNew.setMouseOver(true);
        }
        else if(bPlaying.getBounds().contains(x, y)) {
            bPlaying.setMouseOver(true);
        }
        else if(bSettings.getBounds().contains(x, y)) {
            bSettings.setMouseOver(true);
        }
    }

    /**
     * Exit the program on 'escape' key press
     * @param e - key event
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    /**
     * ImportImg to load in the background to be displayed on the menu. This does not include the buttons.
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

    /**
     * Draws the buttons on screen.
     * @param g - graphics object
     */
    private void drawButtons(Graphics g) {
        bNew.draw(g);
        bPlaying.draw(g);
        bSettings.draw(g);
    }

    /**
     * Getter for the image to be used in testing
     */
    private BufferedImage getImg() {
        return loadScreen;
    }

}
