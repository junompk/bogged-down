package scenes;

import main.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;

import static org.junit.jupiter.api.Assertions.*;

class SettingsTest {
    /**
     * Test the Settings class functionality, limited since unused currently
     */

    private Settings settings;
    private Game game;

    @BeforeEach
    void setUp() {
        // Initialize a mock Game object for testing
        game = new Game(); // Adjust as necessary for your Game class
        settings = new Settings(game);
    }

    @Test
    void testImageImport() {
        // Verify that the image was imported correctly
        BufferedImage img = settings.getImg(); // Assuming you have a getter for the img
        assertNotNull(img, "Image should not be null after import.");
    }

}
