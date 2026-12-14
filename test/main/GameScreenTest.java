package main;

import inputs.KeyboardListener;
import inputs.MyMouseListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.awt.event.KeyListener;
import java.awt.event.MouseListener;

import static org.junit.jupiter.api.Assertions.*;

class GameScreenTest {
    /**
     * Test the GameScreen functionality
     */

    private Game game;
    private GameScreen gameScreen;

    @BeforeEach
    void setUp() {
        game = new Game(); // Create a game instance
        gameScreen = new GameScreen(game);
    }

    @Test
    void testConstructorInitializesGame() {
        // Check that the Game object is initialized in GameScreen
        assertNotNull(gameScreen, "GameScreen should be initialized.");
        assertEquals(game, gameScreen.game, "Game object should be correctly assigned.");
    }

    @Test
    void testSetPanelSize() {
        // Verify that the panel size is set correctly after constructor is called
        gameScreen.setPanelSize();

        Dimension size = new Dimension(gameScreen.getWidth(), gameScreen.getHeight());
        assertEquals(size, gameScreen.getPreferredSize(), "Preferred size should be set correctly.");
        assertEquals(size, gameScreen.getMinimumSize(), "Minimum size should be set correctly.");
        assertEquals(size, gameScreen.getMaximumSize(), "Maximum size should be set correctly.");
    }

    @Test
    void testInitInputs() {
        // Initialize inputs
        gameScreen.initInputs();

        // Verify that Mouse and Key listeners are set up
        boolean mouseListenerFound = false;
        for (MouseListener listener : gameScreen.getMouseListeners()) {
            if (listener instanceof MyMouseListener) {
                mouseListenerFound = true;
                break;
            }
        }
        assertTrue(mouseListenerFound, "Mouse listener should be initialized.");

        boolean keyListenerFound = false;
        for (KeyListener listener : gameScreen.getKeyListeners()) {
            if (listener instanceof KeyboardListener) {
                keyListenerFound = true;
                break;
            }
        }
        assertTrue(keyListenerFound, "Keyboard listener should be initialized.");
    }
}
