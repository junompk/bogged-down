package ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.*;

public class ButtonTest {
    /**
     * Verify functionality of the button class
     */

    private Button myButton;
    private String buttonPath = "/buttons/button_save";
    private int x = 100;
    private int y = 200;

    @BeforeEach
    void setUp() {
        myButton = new Button(buttonPath, x, y);
    }

    @Test
    public void testButtonInitialization() {
        // Verify that x, y coordinates are set correctly
        assertEquals(x, myButton.x);
        assertEquals(y, myButton.y);

        // Verify that the button path is set correctly
        assertEquals(buttonPath, myButton.buttonpath);
    }

    @Test
    public void testBoundsInitialization() {
        // Ensure the bounds rectangle is calculated correctly based on image dimensions
        Rectangle bounds = myButton.getBounds();
        assertNotNull(bounds, "Button bounds should not be null after initialization.");

        // Check if bounds are at least being set (exact values depend on the image dimensions and may need adjustment)
        assertTrue(bounds.getWidth() > 0 && bounds.getHeight() > 0, "Button bounds should have positive width and height.");
    }

    @Test
    public void testMouseOverState() {
        // Test setting and getting the mouseOver state
        myButton.setMouseOver(true);
        assertTrue(myButton.mouseOver, "Mouse over should be true when set to true.");

        myButton.setMouseOver(false);
        assertFalse(myButton.mouseOver, "Mouse over should be false when set to false.");
    }

    @Test
    public void testImageLoading() {
        // Mock InputStreams for image loading for regular and alt versions
        InputStream is1 = getClass().getResourceAsStream(buttonPath + ".png");
        InputStream is2 = getClass().getResourceAsStream(buttonPath + "_alt.png");

        try {
            BufferedImage img = ImageIO.read(is1);
            BufferedImage imgAlt = ImageIO.read(is2);

            // Check if the images are loaded correctly
            assertNotNull(img, "The main button image should not be null.");
            assertNotNull(imgAlt, "The alternate button image should not be null.");

            // Check if both images have valid dimensions (assuming non-zero dimensions)
            assertTrue(img.getWidth() > 0 && img.getHeight() > 0, "Main image should have valid dimensions.");
            assertTrue(imgAlt.getWidth() > 0 && imgAlt.getHeight() > 0, "Alternate image should have valid dimensions.");

        } catch (IOException e) {
            fail("Image loading should not throw an exception.");
        }
    }
}
