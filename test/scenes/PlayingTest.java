package scenes;

import main.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.image.BufferedImage;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

class PlayingTest {
    /**
     * Test the playing class functionality
     */
    private Playing playing;
    private Game mockGame;

    @BeforeEach
    void setUp() {
        // Create a mock Game object for testing
        mockGame = new Game();
        playing = new Playing(mockGame);

        // Set up a mock Graphics object using a BufferedImage
        BufferedImage bufferedImage = new BufferedImage(1920, 1080, BufferedImage.TYPE_INT_ARGB);
    }

    @Test
    void testPlayingInitialization() {
        assertNotNull(playing, "Playing scene should be initialized.");
        assertNotNull(playing.getGame(), "Game object should be set in the Playing scene.");
    }

    @Test
    void testImageLoading() {
        // Check if images have been loaded
        assertFalse(playing.imgs.isEmpty(), "Images should be loaded during initialization.");
    }

    @Test
    void testImageImport() {
        // Test importing an image
        String testImagePath = "/shop_v2.png"; // Change this to your test image path
        InputStream is = getClass().getResourceAsStream(testImagePath);
        assertNotNull(is, "Image resource should be available.");
    }

    @Test
    void testMouseClicked() {
        // Simulate a mouse click and verify no exceptions are thrown
        assertDoesNotThrow(() -> playing.mouseClicked(100, 100), "Mouse click should not throw exceptions.");
    }

    @Test
    void testMouseMoved() {
        // Simulate mouse movement and verify no exceptions are thrown
        assertDoesNotThrow(() -> playing.mouseMoved(100, 100), "Mouse move should not throw exceptions.");
    }
}
