package ui;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * This class represents quality data for a given object
 * Included is the
 * - name of the object (ie sword)
 * - quality of the object (ie sharp)
 * - gold value of the object (ie 125 gold)
 * - experience granted (ie 30 xp)
 * - quality image (image to be shown at end of mini-game)
 * - invImage (image to be displayed in place of inventory slot)
 * - hoverImage (image to be shown when the user hovers over inventory image)
 */
public class QualityData {
    String name;
    String quality;
    int goldValue;
    int experienceGranted;
    BufferedImage qualityImage;
    BufferedImage invImage;
    BufferedImage hoverImage;

    /**
     * assign the variables to the object
     */
    QualityData(String name, String quality, int goldValue, int experienceGranted, String qualityPath, String invPath, String hoverPath) {
        this.name = name;
        this.quality = quality;
        this.goldValue = goldValue;
        this.experienceGranted = experienceGranted;
        this.qualityImage = importImg(qualityPath);
        this.invImage = importImg(invPath);
        this.hoverImage = importImg(hoverPath);
    }

    /**
     * Import the sprite image
     * @param path - path to sprite
     * @return - sprite image
     */
    private static BufferedImage importImg(String path) {
        try (InputStream is = QualityHandler.class.getResourceAsStream(path + ".png")) {
            if (is == null) {
                throw new RuntimeException("Image not found: " + path);
            }
            return ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load image: " + path, e);
        }
    }
}
