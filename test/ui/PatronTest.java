package ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.File;

class PatronTest {

    private Patron patron;
    private BufferedImage sprite;
    private String[] dialogOptions;

    @BeforeEach
    void setUp() throws IOException {
        sprite = ImageIO.read(new File("src/test/resources/patronSprite.png"));
        dialogOptions = new String[] {"Hello!", "Goodbye!", "How are you?"};
        patron = new Patron(sprite, dialogOptions);
    }

    @Test
    void testGetSprite() {
        assertNotNull(patron.getSprite(), "Sprite image should not be null.");
    }

    @Test
    void testGetSelectedDialog() {
        String dialog = patron.getSelectedDialog();
        assertNotNull(dialog, "Dialog should not be null.");
        assertTrue(dialog.equals("Hello!") || dialog.equals("Goodbye!") || dialog.equals("How are you?"),
                "Dialog should be one of the options.");
    }
}
