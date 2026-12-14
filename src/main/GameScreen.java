package main;

import inputs.KeyboardListener;
import inputs.MyMouseListener;

import javax.swing.*;
import java.awt.*;

/**
 * This class manages the game screen shown to the user
 */
public class GameScreen extends JPanel {

    private Dimension size;
    Game game;
    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;

    /**
     * GameScreen constructor to intialize the game and set the panel size
     * @param game
     */
    public GameScreen(Game game) {
        this.game = game;
        setPanelSize();
    }

    /**
     * Sets the panel size using the dimensions taken in when the class was created
     */
    void setPanelSize() {
        size = new Dimension(getWidth(), getHeight());
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    /**
     * Initializes the listeners for functions in the game such as the mouse click listener and keyboard listener.
     * Actions taken using the keyboard and mouse have affects on what is displayed on screen.
     */
    public void initInputs() {
        myMouseListener = new MyMouseListener(game);
        keyboardListener = new KeyboardListener(game);

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);

        requestFocus();
    }

    /**
     * Renders the game using graphics object
     * @param g the <code>Graphics</code> object to protect
     */
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        game.getRender().render(g);
    }
}
