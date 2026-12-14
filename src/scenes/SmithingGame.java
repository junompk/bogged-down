package scenes;

import main.Game;
import ui.Button;
import ui.NumberConverter;
import ui.QualityHandler;
import ui.ItemInfo;

import javax.imageio.ImageIO;
import javax.swing.Timer;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

import static main.GameStates.PLAYING;
import static main.GameStates.SetGameState;

/**
 * This class represents the smithing mini-game when the user is in the playing scene and selects
 * the key 'e' while near the anvil. In this class, an animation plays over a sword sprite where a user
 * must click at set intervals. How accurate the user is when clicking causes the weapon to be of a certain
 * quality level and value and grants experience. The user then has the option to save the sword to their
 * inventory for selling, or destroy it.
 */
public class SmithingGame extends GameScene implements SceneMethods {
    // --- Constants ---
    private static final int RECT_X = 315;
    private static final int RECT_Y = 675;
    private static final int LONG_RECT_WIDTH = 1000;
    private static final int LONG_RECT_HEIGHT = 50;
    private static final int NUMBER_OF_SECTIONS = 6;  // Sword split into 6 equal parts
    private static final int SCALE_FACTOR = 6;
    private static final int MAX_MOVEMENTS = 1;  // Stop after one full back-and-forth motion
    private static final int MOVEMENT_SPEED = 10; // Speed factor (increase to make the point move faster)
    private static final int TIMER_DELAY = 10;    // Timer delay in milliseconds (decrease for faster animation)

    // --- Game State Variables ---
    private double pointX = RECT_X;
    private boolean movingRight = true;
    private int completedMovements = 0;
    private int totalClicks = 0;
    private int clickedSectionsCount = 0;
    private ArrayList<Point> clickedSections = new ArrayList<>();
    boolean gameStarted = false;
    private boolean[] swordSectionsVisible = new boolean[NUMBER_OF_SECTIONS];  // Track visibility of each section
    private Rectangle[] swordBounds = new Rectangle[NUMBER_OF_SECTIONS];
    private boolean accuracyCalculated = false;

    // --- Image Assets ---
    private BufferedImage backgroundImg;
    private BufferedImage swordSharp;
    private BufferedImage swordDull;
    private BufferedImage hammerImg;
    private BufferedImage reportBackground;

    // --- Dimensions ---
    private int backGroundWidth;
    private int backgroundHeight;

    // --- Rectangle and Graphics ---
    private Point animatedPoint;

    // --- Game Objects ---
    private final QualityHandler qualityHandler;
    private ItemInfo itemInfo;
    private Button bAdd;
    private Button bDestroy;

    // --- Timer ---
    Timer timer;

    private NumberConverter reportNumberConverter;
    private int[] accuracyNumbers = new int[3];

    /**
     * Initialize the assets, buttons, numberConverter, and quality handler.
     * @param game - game obj
     */
    public SmithingGame(Game game) {
        super(game);
        initializeGameAssets();
        initializeButtons();

        reportNumberConverter = new NumberConverter(false, true);
        qualityHandler = new QualityHandler("Sword");
        resetSwordSectionsVisibility();
    }

    /**
     * Allow the dull sword to be restored in the event of a restart
     */
    private void resetSwordSectionsVisibility() {
        Arrays.fill(swordSectionsVisible, true);
    }

    /**
     * Initialize the save and destroy buttons to be shown to the user once the game is complete
     */
    private void initializeButtons() {
        bAdd = new Button("/buttons/button_save", 1250, 1000);
        bDestroy = new Button("/buttons/destroy", 1650, 1000);
    }

    /**
     * Initialize the images to be rendered in the minigame, including the background img,
     * sharp sword, dull sword, accuracy report, and animated hammer image.
     */
    private void initializeGameAssets() {
        backgroundImg = importImg("/minigame-background.png");
        swordSharp = importImg("/minigame-sword-sharp.png");
        swordDull = importImg("/minigame-sword-dull.png");
        hammerImg = importImg("/hammer_front.png");
        reportBackground = importImg("/accuracy_sheet.png");

        backGroundWidth = backgroundImg.getWidth() * SCALE_FACTOR;
        backgroundHeight = backgroundImg.getHeight() * SCALE_FACTOR;
    }

    /**
     * Start the game with initial values and start the animation timer. This class is
     * triggered when the screen is first rendered.
     */
    public void startGame() {
        // TODO: have a pattern and speed for movement as a variable to set different game patterns
        if (!gameStarted) {
            setupSwordBounds();
            initValues();
            gameStarted = true;
            startAnimationTimer();
        }
    }

    /**
     * Start the timer for the hammer animation along the sword length
     */
    private void startAnimationTimer() {
        timer = new Timer(TIMER_DELAY, this::updateAnimation);
        timer.start();  // Start the animation
    }

    /**
     * Update the animation (hammer position) and stop the timer if the game over conditions are met
     * @param e - event
     */
    private void updateAnimation(ActionEvent e) {
        // Stop the animation after one full back-and-forth motion
        if (isGameOver()) {
            gameStarted = false;
            timer.stop();
        }
        movePoint();
    }

    /**
     * Move the animated hammer position to the right or left based on moving right boolean,
     * one full cycle equals a completed movement
     */
    private void movePoint() {
        pointX += movingRight ? MOVEMENT_SPEED * 0.5 : -MOVEMENT_SPEED * 0.5;
        if (pointX >= RECT_X + LONG_RECT_WIDTH ) {
            movingRight = false;
        }
        else if (pointX <= RECT_X) {
            movingRight= true;
            completedMovements++;
        }
        animatedPoint = new Point((int) pointX, RECT_Y + LONG_RECT_HEIGHT / 2);
    }

    /**
     * Set initial values on restarting the game without reinitializing the class
     */
    private void initValues() {
        completedMovements = 0;
        totalClicks = 0;
        clickedSectionsCount = 0;
        pointX = RECT_X;
        accuracyCalculated = false;
        movingRight = true;
        animatedPoint = new Point(RECT_X, RECT_Y + LONG_RECT_HEIGHT / 2);
        clickedSections.clear();
        resetSwordSectionsVisibility();
    }

    /**
     * Render the background image, sword, hammer, and stats based on game over conditions
     * @param g - graphics object
     */
    @Override
    public void render(Graphics g) {
        // Draw background image
        drawBackground(g);
        drawSword(g);

        if(!isGameOver()) {
            drawHammer(g);
        }
        else {
            displayGameStats(g);
        }
    }

    /**
     * Draw the hammer sprite at the animated point
     * @param g
     */
    private void drawHammer(Graphics g) {
        g.drawImage(hammerImg, animatedPoint.x - 96, animatedPoint.y - 192,
                hammerImg.getWidth() * SCALE_FACTOR, hammerImg.getHeight() * SCALE_FACTOR,
                null);
    }

    /**
     * Draw the background image for the scene
     * @param g - graphics object
     */
    private void drawBackground(Graphics g) {
        g.drawImage(backgroundImg, 0, 0, backGroundWidth, backgroundHeight, null);
        g.drawImage(swordSharp, 0, 0, backGroundWidth, backgroundHeight, null);
    }

    /**
     * Draw the sword sections (of the dull sword) based on whether the section has been selected or not
     * @param g
     */
    private void drawSword(Graphics g) {
        // Draw each section of the sword, only if it's visible
        for (int i = 0; i < NUMBER_OF_SECTIONS; i++) {
            if (swordSectionsVisible[i]) {
                Rectangle bounds = swordBounds[i];
                drawSwordSection(g, i, bounds.x, bounds.y, bounds.width, bounds.height);
            }
        }
    }

    /**
     * Draw a subsection of the dull sword sprite over the sharp sword sprite
     * @param g - graphics obj
     * @param i - index of the section to display
     * @param x - x position of the section to display
     * @param y - y position of the section to display
     * @param width - width of the section
     * @param height - height of the section
     */
    private void drawSwordSection(Graphics g, int i, int x, int y, int width, int height) {
        int sectionWidthOriginal = swordDull.getWidth() / NUMBER_OF_SECTIONS;
        int sectionX = i * sectionWidthOriginal;
        BufferedImage subimage = swordDull.getSubimage(sectionX, 0, sectionWidthOriginal, swordDull.getHeight());
        g.drawImage(subimage, x, y, width, height, null);
    }

    /**
     * Once the mini-game is over, display the stats to the user based on how they did in the minigame.
     * The total accuracy of clicks is calculated and the corresponding quality sprite is displayed as well
     * as an accuracy report.
     * @param g - graphics object
     */
    private void displayGameStats(Graphics g) {
        if(!accuracyCalculated) {
            calculateTotalAccuracy();
            getGame().getCharacterInfo().addExperience(itemInfo.getExperienceGranted());
        }
        BufferedImage qualityImage = itemInfo.getQualityImage();
        int qualityGuiX = (getGame().getWidth() - (qualityImage.getWidth() * 5)) / 2;
        g.drawImage(qualityImage, qualityGuiX, 0,
              qualityImage.getWidth() * 5, qualityImage.getHeight() * 5, null);
        displayReport(g);
        bAdd.draw(g);
        bDestroy.draw(g);
    }

    /**
     * Display the report sprite with the corresponding numbers using our number converter class.
     * @param g - graphics object
     */
    private void displayReport(Graphics g) {
        int reportWidth = reportBackground.getWidth() * 6;
        int reportHeight = reportBackground.getHeight() * 6;
        int reportX = (getGame().getWidth() - reportWidth - 20);
        int reportY = (getGame().getHeight() - reportHeight) / 3;

        g.drawImage(reportBackground, reportX, reportY,
                reportBackground.getWidth() * 6, reportBackground.getHeight() * 6, null);

        // get number sprites
        int yOffset = reportY + 20;
        int xPos = reportX + reportWidth - 135;
        for (int accuracyNumber : accuracyNumbers) {
            reportNumberConverter.renderNumber(g, accuracyNumber, xPos, yOffset);
            yOffset += 70;
        }
    }

    /**
     * Calculate the total accuracy of clicks using the sections clicked, total clicks,
     * and the average accuracy from center of sections (100 if in buffer zone, 75 if in good zone,
     * 50 in poor zone). Get the average accuracy across these metrics and get the corresponding
     * quality sprite.
     */
    private void calculateTotalAccuracy() {
        double accuracy = Math.round(clickedSectionsCount * 100.0 / totalClicks);
        double rectangleAccuracy = (clickedSectionsCount * 100.0 / NUMBER_OF_SECTIONS);
        double accuracyOfClicks = (accuracy + rectangleAccuracy) / 2;

        double accuracyFromCenter = getAccuracyFromCenter();
        double average = (accuracyOfClicks + accuracyFromCenter) / 2;

        accuracyNumbers[0] = (int) Math.round(average);
        accuracyNumbers[1] = totalClicks - clickedSectionsCount;
        accuracyNumbers[2] = clickedSectionsCount;

        itemInfo = qualityHandler.calculateQualityLevel(average);
        accuracyCalculated = true;
    }

    /**
     * Determine the accuracy of the section clicked from center of the section.
     * In the future the buffer-zone will be adjustable based on the users skills and weapon type.
     * @return - accuracy from center of the sprite
     */
    private double getAccuracyFromCenter() {
        double accuracyFromCenter = 0;
        for (Point swordPoint: clickedSections) {
            int sectionIndex = swordPoint.y;
            Rectangle section = swordBounds[sectionIndex];
            int sectionXCenter = section.x + (section.width / 2);
            int distanceToCenter = Math.abs(swordPoint.x - sectionXCenter);
            double accuracy = calculateAccuracy(distanceToCenter, section.width);
            accuracyFromCenter += accuracy;
        }
        accuracyFromCenter = accuracyFromCenter / clickedSections.size();
        return accuracyFromCenter;
    }

    /**
     * Calculate the accuracy from center of the section (100 if in buffer zone, 75 if
     * in good zone, 50 if in poor zone)
     * @param distance - distance from center of the section
     * @param sectionSize - width of the section
     * @return - accuracy double
     */
    private static double calculateAccuracy(int distance, int sectionSize) {
        int bufferZone = 30; // TODO: This will come from character skill sheet
        int maxDistance = sectionSize / 2;

        if(distance <= bufferZone) {
            return 100.0; // perfect
        }
        else if (distance <= bufferZone + (maxDistance - bufferZone) / 2) {
            return 75.0; // good
        }
        else if (distance <= maxDistance) {
            return 50.0; // poor
        }
        else {
            return 0.0; // outside of square
        }
    }

    /**
     * Calculate the sword boundaries one time, separate the bounds into sections for rendering the
     * dull sword on top of the sharp sword
     */
    private void setupSwordBounds() {
        int scaledSwordWidth = swordDull.getWidth() * SCALE_FACTOR;
        int scaledSwordHeight = swordDull.getHeight() * SCALE_FACTOR;
        int centerX = (getGame().getWidth() - scaledSwordWidth) / 2 - 163;
        int centerY = (getGame().getHeight() - scaledSwordHeight) / 2 + 165;
        int sectionWidth = scaledSwordWidth / NUMBER_OF_SECTIONS;

        for (int i = 0; i < NUMBER_OF_SECTIONS; i++) {
            swordBounds[i] = new Rectangle((centerX + (i * sectionWidth)), centerY, sectionWidth, scaledSwordHeight);
        }
    }

    /**
     * Check if end conditions are met (max movements of animated point, or if all sections have been
     * clicked on)
     * @return - boolean representing game over, true if game ended, false otherwise
     */
    private boolean isGameOver() {
        return completedMovements >= MAX_MOVEMENTS || clickedSectionsCount >= NUMBER_OF_SECTIONS;
    }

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
     * If the game is running, add to total clicks and handle the rectangle click.
     * Otherwise check if within bounds of the buttons displayed when the game is over
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseClicked(int x, int y) {
        if (!isGameOver()) {
            totalClicks++;
            handleRectangleClick();
        }
        else {
            handleGameOverClick(x, y);
        }
    }

    /**
     * Handle click while the game is running, if clicked while the animated point is in a section,
     * add it to the clicked sections array and increase the number of sections clicked. If the section
     * is visible, turn it invisible.
     */
    private void handleRectangleClick() {
        for (int i = 0; i < NUMBER_OF_SECTIONS; i++) {
            if(swordBounds[i].contains(animatedPoint.x, animatedPoint.y) && swordSectionsVisible[i]) {
                Point SectionAndPoint = new Point(animatedPoint.x, i); // tracking clicked x location and index of section
                clickedSections.add(SectionAndPoint);
                clickedSectionsCount++;
                swordSectionsVisible[i] = false;
                break;
            }
        }
    }

    /**
     * Check if buttons are clicked on if the game is over and buttons are visible
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    void handleGameOverClick(int x, int y) {
        if(bDestroy.getBounds().contains(x, y)) {
            SetGameState(PLAYING);
        } else if (bAdd.getBounds().contains(x, y)) {
            // Add to inventory
            addToInventory();
            SetGameState(PLAYING);
        }
    }

    /**
     * Add an item to an inventory if it is not full, this is triggered if the user selects
     * the save button when the game has ended
     */
    private void addToInventory() {
        // TODO notify the user in some way that the inventory is full and they have
        //  to get rid of stuff
        if(!getGame().getInventory().isInventoryFull()) {
            getGame().getInventory().addToInventory(itemInfo);
        }
    }

    /**
     * Handle hovering over the game over buttons (save and destroy)
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseMoved(int x, int y) {
        if(isGameOver()) {
            bAdd.setMouseOver(bAdd.getBounds().contains(x, y));
            bDestroy.setMouseOver(bDestroy.getBounds().contains(x, y));
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
    }
}