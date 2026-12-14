package scenes;

import main.Game;
import main.GameStates;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ui.Button;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class MenuTest {
    /**
     * Test the menu class functionality
     */
    private Menu menu;
    private Game mockGame;
    private Button bNew;
    private Button bPlaying;
    private Button bSettings;

    @BeforeEach
    void setUp() {
        // Create a mock Game object for testing
        mockGame = new Game();
        menu = new Menu(mockGame);
        bNew = new Button(
                "/buttons/button_new",
                960,
                378
        );
        bPlaying = new Button(
                "/buttons/button_continue",
                960,
                552
        );
        bSettings = new Button(
                "/buttons/button_settings",
                960,
                726
        );
        // Set up a mock Graphics object using a BufferedImage
        BufferedImage bufferedImage = new BufferedImage(1920, 1080, BufferedImage.TYPE_INT_ARGB);
    }

    @Test
    void testMenuInitialization() {
        assertNotNull(menu, "Menu should be initialized.");
        assertNotNull(menu.getGame(), "Game object should be set in the Menu.");
    }

    @Test
    void testButtonInitialization() {
        assertNotNull(bNew, "New Game button should be initialized.");
        assertNotNull(bPlaying, "Playing button should be initialized.");
        assertNotNull(bSettings, "Settings button should be initialized.");
    }

    @Test
    void testMouseClickNewGame() {
        // Simulate clicking the new game button
        menu.mouseClicked(960, 378); // Coordinates for the 'New Game' button

        // Check if the game state is set to PLAYING
        assertEquals(GameStates.PLAYING, GameStates.gameState, "Game state should be set to PLAYING after clicking New Game.");
    }

    @Test
    void testMouseClickContinueGame() {
        // Simulate clicking the continue game button
        menu.mouseClicked(960, 552); // Coordinates for the 'Continue Game' button

        // Check if the game state is set to PLAYING
        assertEquals(GameStates.PLAYING, GameStates.gameState, "Game state should be set to PLAYING after clicking Continue Game.");
    }


    @Test
    void testImageLoading() {
        // Ensure that the loadScreen image has been loaded
        assertNotNull(menu.loadScreen, "Load screen image should be loaded.");
    }
}
