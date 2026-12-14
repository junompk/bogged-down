package main;

import helpers.CharacterInfo;
import helpers.LoadSave;
import scenes.*;
import ui.ItemInfo;

import javax.swing.*;

/**
 * @author Juno Park
 * Class: CS5010 Fall 2024
 * Professor: Dr. Dym

 * This code represents my Final project. This is a simple blacksmithing mini-game.
 * I used KaarinGaming tutorials for the base of the engine in the game as recommended by
 * Dr. Dym. I followed along on the tutorial for tower defence (ep 1-5) to set up the FPS, UPS,
 * render, and thread logic. I then altered the rest of the code to build out a game of my own.
 * Every sprite is created by me.

 * This class manages the game by initializing the classes, setting up a stable game by managing
 * the frames-per-second and updates-per-second, and building the game panel using JFrame and JPanel.

 * This game has a lot of room for improvement and added features, such as simplification and encapsulation.
 * I did my best to make each class as efficient and stable as I can, but there are a few bugs listed where I noticed
 * them the most.
 */
public class Game extends JFrame implements Runnable{
    private GameScreen gameScreen;
    private Thread gameThread;

    private final double FPS_SET = 120.0;
    private final double UPS_SET = 60.0;

    // Classes
    private Render render;
    private Menu menu;
    private Playing playing;
    private Settings settings;
    private SmithingGame smithingGame;
    private Inventory inventory;
    private CharacterInfo characterInfo;
    private SaveFileLoader saveFileLoader;

    /**
     * Constructor to initialize classes and settings for the game screen.
     */
    public Game() {
        initClasses();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        setUndecorated(true);
        setLocationRelativeTo(null);
        setResizable(false);

        add(gameScreen);
        pack();
        setVisible(true);

        playing.addImgPositions();
    }

    /**
     * Initializing the classes within the game.
     */
    private void initClasses() {
        render = new Render(this);
        gameScreen = new GameScreen(this);
        menu = new Menu(this);
        playing = new Playing(this);
        settings = new Settings(this);
        smithingGame = new SmithingGame(this);
        inventory = new Inventory(this); // handle save file stuff
        characterInfo = new CharacterInfo();
        saveFileLoader = new SaveFileLoader(this);
    }


    /**
     * Initiate smithing mini-game, used to revert the values for replaying without reinitializing the class
     */
    public void initNewSmithingGame() {
        smithingGame.startGame();
    }

    /**
     * Initialize the inventory, this has to be done separately to the load classes because it needs
     * the game to be rendered first for proper sizing
     */
    public void initInventory() {
        inventory.loadSaveSlots();
    }

    /**
     * Initialize the save file loader, this is done separately to the load classes because it needs
     * the game to be rendered first for proper sizing
     */
    public void initSaveFileLoader() {
        saveFileLoader.loadSaveSlots();
    }

    /**
     * This function loads data from a save file, it sends data loaded in to the inventory and
     * sets the characterInfo with gold and experience.
     * @param saveName - name of the save file to retrieve the data from
     */
    public void loadSaveData(String saveName) {
        Object[] gameData = LoadSave.GetSaveFile(saveName);
        int gold = (int) gameData[0];
        int loadedLevel = (int) gameData[1];
        characterInfo.setGold(gold);
        characterInfo.setExperience(loadedLevel);
        inventory.loadInventoryFromSave((ItemInfo[]) gameData[2]);
    }

    /**
     * Saves inventory and character info to a save file with a given name
     * @param fileName - name of file to write to
     */
    public void saveData(String fileName) {
        int gold = characterInfo.getGold();
        int experience = characterInfo.getExperience();
        ItemInfo[] inventoryData = inventory.getInventorySlots();
        LoadSave.WriteToFile(fileName, gold, experience, inventoryData);
    }

    /**
     * Deletes a save file with a given name
     * @param fileName - name of file to delete
     */
    public void deleteSaveData(String fileName) {
        LoadSave.deleteSaveFile(fileName);
    }

    /**
     * Creating a game thread, the threads will help the game work more smoothly by rendering different functions of
     * the game in separate threads. In the future there will be an additional thread for the minigame to not
     * interfere with the main game run.
     */
    private void start() {
        gameThread = new Thread(this) {
        };

        gameThread.start();
    }

    /**
     * Unimplemented method to be used in the future to handle updating the game data
     */
    private void updateGame() {
        //
    }

    /**
     * Main runner for the game, which initializes this class and the gameScreen inputs
     * @param args
     */
    public static void main(String[] args) {
        Game game = new Game();
        game.gameScreen.initInputs();
        game.start();
    }

    /**
     * Override method for running the game. This code creates an FPS and UPS and was created following tutorials
     * from Kaarin gaming. This game is set to have 120 fps and 60 ups to create a relatively stable game. These
     * values print to the console once per second.
     */
    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / FPS_SET; //1 second in nanoseconds divided by 120 to get 120 frames/second;
        double timePerUpdate = 1000000000.0 / UPS_SET;

        long lastFrame = System.nanoTime();
        long lastUpdate = System.nanoTime();
        long lastTimeCheck = System.currentTimeMillis();

        int frames = 0;
        int updates = 0;

        long now;
        while (true) {
            now = System.nanoTime();
            // Render
            if(now - lastFrame >= timePerFrame) {
                repaint();
                lastFrame = now;
                frames++;
            }
            // Update
            if(now- lastUpdate >= timePerUpdate) {
                updateGame();
                lastUpdate = now;
                updates++;
            }
            // Checking FPS and UPS
            if(System.currentTimeMillis() - lastTimeCheck >= 1000) {
                frames = 0;
                updates = 0;
                lastTimeCheck = System.currentTimeMillis();
            }

        }
    }

    /**
     * Get render class
     * @return - render class
     */
    public Render getRender() {
        return render;
    }

    /**
     * Get menu class
     * @return - menu class
     */
    public Menu getMenu() {
        return menu;
    }

    /**
     * Get playing class
     * @return - playing class
     */
    public Playing getPlaying() {
        return playing;
    }

    /**
     * Get settings class
     * @return - settings class
     */
    public Settings getSettings() {
        return settings;
    }

    /**
     * Gets the smithing game class
     * @return - smithing game class
     */
    public SmithingGame getSmithingGame() { return smithingGame;}

    /**
     * Gets the inventory class
     * @return - inventory class
     */
    public Inventory getInventory() { return inventory; }

    /**
     * Gets the save file loader class
     * @return - save file loader class
     */
    public SaveFileLoader getSaveFileLoader() { return saveFileLoader; }

    /**
     * Gets the character info class
     * @return - character info class
     */
    public CharacterInfo getCharacterInfo() { return characterInfo; }

}
