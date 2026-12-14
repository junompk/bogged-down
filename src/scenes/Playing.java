package scenes;

import main.Game;
import ui.Button;
import ui.NumberConverter;
import ui.Patron;
import ui.PatronHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import static main.GameStates.*;

/**
 * The playing scene is the main interactable scene for the character. This scene has the most
 * sprites and interactable objects.
 * Included sprites in this scene are the anvil, character, forge, patrons, shop, level indicator, gold indicator,
 * frame, and interaction indicators (press e button, exclamation point).
 * From this screen a user can open their inventory, initiate the minigame, walk around, and sell to patrons.
 */
public class Playing extends GameScene implements SceneMethods {
    private static final int MOVE_SPEED = 20;
    private static final int SCALE_FACTOR = 6;
    private static final long PATRON_DELAY = 5000;
    private static final Patron EMPTY_PATRON = new Patron(null, null);

    private static final int ANVIL_X1 = 500, ANVIL_Y1 = 400, ANVIL_X2 = 1000, ANVIL_Y2 = 610;
    private static final int BOUNDARY_X1 = 100, BOUNDARY_Y1 = 350, BOUNDARY_X2 = 1700, BOUNDARY_Y2 = 900;

    ArrayList<BufferedImage> imgs = new ArrayList<>();
    private ArrayList<Point> imgPositions = new ArrayList<>();
    private BufferedImage pressE, exclamation, levelBar;
    private Button inventoryButton;
    private Patron currentPatron;
    private NumberConverter numberConverter, goldNumberConverter;
    private PatronHandler patronHandler;

    private long lastPatronChangeTime = 0;
    private int gameX, gameY;

    /**
     * Constructor for Playing Scene includes generating a patronHandler() which will load
     * and return a random patron to be displayed, 2 number converters; 1 for the gold indicator
     * and 1 for the level indicator, as well as importing the image sprites to be used in the scene.
     *
     * @param game - implements game class
     */
    public Playing(Game game) {
        super(game);
        this.patronHandler = new PatronHandler();
        this.numberConverter = new NumberConverter(false, false);
        this.goldNumberConverter = new NumberConverter(true, false);
        this.currentPatron = EMPTY_PATRON;
        loadImages();
    }

    /**
     * Load the images to be used on screen on initialization. The images in the imgs array
     * have to be loaded in order for correct layering.
     */
    private void loadImages() {
        imgs.add(importImg("/blacksmith_shop.png"));
        imgs.add(importImg("/blacksmith_man_outlined.png"));
        imgs.add(importImg("/anvil.png"));
        imgs.add(importImg("/grindstone.png"));
        imgs.add(currentPatron.getSprite());
        imgs.add(importImg("/frame.png"));

        inventoryButton = new Button("/buttons/inventory_button", 1840, 70);
        pressE = importImg("/buttons/press_e.png");
        exclamation = importImg("/buttons/exclamation.png");
        levelBar = importImg("/level.png");
    }

    /**
     * Retrieve a random patron to display on screen using patronHandler class.
     * Bug: The 5-second refresh is not timed correctly
     * The patron *should* only be allowed to be displayed at least 5 seconds after the
     * previous patron has been sold a weapon to.
     */
    private void getNewPatron() {
        if (System.currentTimeMillis() - lastPatronChangeTime >= PATRON_DELAY) {
            this.currentPatron = patronHandler.getRandomPatron();
            imgs.set(4, currentPatron.getSprite());
            lastPatronChangeTime = System.currentTimeMillis();
        }
        else {
            currentPatron = EMPTY_PATRON;
            imgs.set(4, null);
        }
    }

    /**
     * Potentially inefficient way of finding the center point (x, y) of an image based on
     * game screen size - the width & height of the scaled image.
     * @param img - image to find the center point of
     * @return - center x and y for the image to display
     */
    private Point getCenteredPoint(BufferedImage img) {
        int width = img.getWidth() * SCALE_FACTOR;
        int height = img.getHeight() * SCALE_FACTOR;
        return new Point((gameX - width) / 2, (gameY - height) / 2);
    }

    /**
     * Create the array of image positions for each image in the image array.
     * This allows the render method to not need to calculate each position every refresh
     */
    public void addImgPositions() {
        gameX = getGame().getWidth();
        gameY = getGame().getHeight();

        imgPositions.add(new Point(getCenteredPoint(imgs.get(0))));
        imgPositions.add(new Point(getCenteredPoint(imgs.get(1)).x, 500));
        imgPositions.add(new Point(getCenteredPoint(imgs.get(2)).x, 760));
        imgPositions.add(new Point(getCenteredPoint(imgs.get(3))));
        imgPositions.add(new Point(getCenteredPoint(imgs.get(0))));
        imgPositions.add(new Point(getCenteredPoint(imgs.get(5))));
    }

    /**
     * Overriding the render object to create a new width and height for each
     * rendered image. The width and height are multiplied by 6 to fit on a generic
     * 1920 x 1080 screen size. Since the pixel play area is at maximum 320 x 180,
     * it is multiplied by 6 for my screen size of 1920x1080.
     *
     * @param g - graphics object defined by Sami Shaio, Arthur van Hoff
     */
    @Override
    public void render(Graphics g) {
        if (currentPatron == EMPTY_PATRON) getNewPatron();

        renderImages(g);
        displayGold(g);
        displayLevel(g);
        inventoryButton.draw(g);
        if (isCloseToAnvil()) g.drawImage(pressE, 950, 725, pressE.getWidth(), pressE.getHeight(), null);
        if (currentPatron != EMPTY_PATRON && isCloseToPatron()) g.drawImage(exclamation, 200, 350, pressE.getWidth(), pressE.getHeight(), null);
        if (gameState.isInventoryOpen()) getGame().getInventory().render(g);
    }

    /**
     * Render the images in the imgs array in order, also reference the previously created
     * positions for each image to display.
     * @param g - graphics object
     */
    private void renderImages(Graphics g) {
        for (int i = 0; i < imgs.size(); i++) {
            BufferedImage img = imgs.get(i);
            if(img != null) {
                Point position = imgPositions.get(i);
                g.drawImage(img, position.x, position.y, img.getWidth() * SCALE_FACTOR,
                        img.getHeight() * SCALE_FACTOR, null);
            }
        }
    }

    /**
     * Display the gold amount on the top right of the screen using numberConverter class
     * @param g - graphics object
     */
    private void displayGold(Graphics g) {
        goldNumberConverter.renderNumber(g, getGame().getCharacterInfo().getGold(), 1750, 20);
    }

    /**
     * Display the level indicator on the screen on the top left
     * @param g - graphics object
     */
    private void displayLevel(Graphics g) {
        int level = Math.round(getGame().getCharacterInfo().getExperience() / 100f);
        g.drawImage(levelBar, 100, 15, levelBar.getWidth() * SCALE_FACTOR, levelBar.getHeight() * SCALE_FACTOR, null);
        numberConverter.renderNumber(g, level, 625, 20);
    }

    /**
     * Check if the character is close to the anvil using the anvil boundaries
     * @return - true if the character is close to the anvil, false otherwise
     */
    private boolean isCloseToAnvil() {
        Point blacksmithPosition = imgPositions.get(1);
        return blacksmithPosition.x >= ANVIL_X1 && blacksmithPosition.x <= ANVIL_X2 &&
                blacksmithPosition.y >= ANVIL_Y1 && blacksmithPosition.y <= ANVIL_Y2;
    }

    /**
     * Check if the character is close to the patron using the walking boundaries.
     * @return - boolean for if the character is close to the patron
     */
    private boolean isCloseToPatron() {
        return imgPositions.get(1).x <= BOUNDARY_X1 + 200;
    }

    /**
     * Handle mouse clicked interaction for the inventory button
     * @param x - x position of the mouse click
     * @param y - y position of the mouse click
     */
    @Override
    public void mouseClicked(int x, int y) {
        if (inventoryButton.getBounds().contains(x, y)) gameState.toggleInventory();
    }

    /**
     * Handle mouse moved for the inventory button and trigger the mouseover sprite.
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseMoved(int x, int y) {
        inventoryButton.setMouseOver(inventoryButton.getBounds().contains(x, y));
    }


    /**
     * Override keypressed event to handle interactions such as toggling inventory
     * with the 'i' key, moving the character with 'w,a,s,d' keys, and going back to
     * the menu with escape key.
     * @param e
     */
    @Override
    public void keyPressed(KeyEvent e) {
        // NEW ANIMATION CONTROLS
//        player.setMovement(1, 0);    // Right
//        player.setMovement(-1, 0);   // Left
//        player.setMovement(0, -1);   // Up
//        player.setMovement(1, -1);   // Up-right
//        player.setMovement(0, 0);    // Idle


        // Toggling inventory is allowed whether the game is paused
        if (e.getKeyCode() == KeyEvent.VK_I) {
            gameState.toggleInventory();
            return;
        }

        // Ignore key pressed if game is paused
        if (gameState.isGamePaused()) return;


        // positions for zoomed in character image
        Point position = imgPositions.get(1);
        int newWidth = imgs.get(1).getWidth() * 6;
        int newHeight = imgs.get(1).getHeight() * 6;

        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
                moveUp(position);

                break;
            case KeyEvent.VK_S:
                moveDown(position, newHeight);
                break;
            case KeyEvent.VK_A:
                moveLeft(position);
                break;
            case KeyEvent.VK_D:
                moveRight(position, newWidth);
                break;
            case KeyEvent.VK_E:
                handleInteraction();
                break;
            case KeyEvent.VK_ESCAPE:
                // bug - future iteration should reset save on going back to menu
                SetGameState(MENU);
        }
    }

    /**
     * Move the character sprite north
     * @param position - current position
     */
    private void moveUp(Point position) {
        if (position.y - MOVE_SPEED >= BOUNDARY_Y1) {
            position.y -= MOVE_SPEED;
        }
    }

    /**
     * Move the character sprite south
     * @param position - current position
     * @param newHeight - height of sprite
     */
    private void moveDown(Point position, int newHeight) {
        if (position.y + newHeight + MOVE_SPEED <= BOUNDARY_Y2) {
            position.y += MOVE_SPEED;
        }
    }

    /**
     * Move the character sprite to the left
     * @param position - current position
     */
    private void moveLeft(Point position) {
        if (position.x - MOVE_SPEED >= BOUNDARY_X1) {
            position.x -= MOVE_SPEED;
        }
    }

    /**
     * Move the character sprite to the right
     * @param position - current position
     * @param newWidth - width of sprite
     */
    private void moveRight(Point position, int newWidth) {
        if (position.x + newWidth + MOVE_SPEED <= BOUNDARY_X2) {
            position.x += MOVE_SPEED;
        }
    }

    /**
     * If the character is close to an interactable (anvil or patron) and hits the
     * interact button (e), alter the game to match the interaction.
     * For the patron, in the future I would like to have the patron request a specific
     * quality of weapon, and for the character to choose the item to sell from their inventory.
     */
    private void handleInteraction() {
        // Start the minigame
        if (isCloseToAnvil()) {
            getGame().initNewSmithingGame();
            SetGameState(SMITHINGGAME);
        }
        // Demo only: Sell the latest weapon to the patron
        if (isCloseToPatron()) {
            int gold = getGame().getInventory().removeLastItemFromInventory();
            if (gold > 0) {
                getGame().getCharacterInfo().addGold(gold);
                getNewPatron();
                lastPatronChangeTime = System.currentTimeMillis();
            }
            // TODO: else display some sort of indication that inventory is empty
        }
    }

    /**
     * ImportImg method is taking in sprites and adding them to an image array.
     * The array is used to render in the order they are added to this array.
     *
     * @param path - Path to image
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