package ui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * This class manages the various patrons by loading them in and assigning their dialogs.
 */
public class PatronHandler {
    private final BufferedImage[] patronsImages = new BufferedImage[3];
    private final String[][] patronDialogs = new String[3][3];  // 3 patrons, 3 dialog options for each patron

    /**
     * Load all possible patrons and their dialog options
     */
    public PatronHandler() {
        // Load patron images
        patronsImages[0] = importImg("/patrons/knight_man.png");
        patronsImages[1] = importImg("/patrons/sorceror_woman.png");
        patronsImages[2] = importImg("/patrons/frog_patron.png");

        // Initialize dialog options for each patron
        patronDialogs[0] = new String[] {""};
        patronDialogs[1] = new String[] {""};
        patronDialogs[2] = new String[] {""};
    }

    /**
     * Return a patron at random
     * @return - Patron object for the playing screen
     */
    public Patron getRandomPatron() {
        int randomIndex = (int) (Math.random() * patronsImages.length);
        return new Patron(patronsImages[randomIndex], patronDialogs[randomIndex]);
    }

    /**
     * Import a sprite image
     * @param path - path to sprite image
     * @return - image
     */
    private BufferedImage importImg(String path) {
        InputStream is = getClass().getResourceAsStream(path);
        try {
            return ImageIO.read(is);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
