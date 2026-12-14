package ui;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * This class initializes sprite sheets of 16x16 pixels and converts an integer into
 * number sprites to be shown to the user.
 * In this class, there are 3 different number sheet types, 1 is normal white text, 1 is
 * gold values that have distinct styling backgrounds and a unit, and the last is tiny numbers
 * to be displayed on the accuracy report.
 * In the future I would like to align these numbers and make this code more efficient. It
 * could also be replaced by a font sheet.
 */
public class NumberConverter {
    private final BufferedImage numberSheetGold;
    private final BufferedImage[] numberSpritesGold = new BufferedImage[10];
    private BufferedImage goldUnit;
    private final BufferedImage numberSheet;
    private final BufferedImage[] numberSprites = new BufferedImage[10];
    private final BufferedImage numberSheetSmall;
    private final BufferedImage[] numberSpritesSmall = new BufferedImage[10];
    boolean isGold;
    boolean isSmall;

    /**
     * Import the images and separate out the numbers into their own array
     * @param isGold - boolean to represent a gold number sprites should be returned
     * @param isSmall - boolean to represent if small numbers should be returned
     */
    public NumberConverter(boolean isGold, boolean isSmall) {
        this.isGold = isGold;
        this.isSmall = isSmall;
        numberSheetGold = importImg("/numberSheetGold");
        numberSheet = importImg("/numberSheet16x16");
        numberSheetSmall = importImg("/numberSheetSmall");
        loadNumberSprites();
    }

    /**
     * Load the sprites by separating out the sprite sheets into individual numbers in arrays
     */
    private void loadNumberSprites() {
        int spriteSize = 16;
        goldUnit = numberSheetGold.getSubimage(0, 0, spriteSize, spriteSize);
        for (int i = 1; i < 11; i++) {
            numberSprites[i-1] = numberSheet.getSubimage((i-1) * spriteSize, 0, spriteSize, spriteSize);
            numberSpritesGold[i-1] = numberSheetGold.getSubimage(i * spriteSize, 0, spriteSize, spriteSize);
            numberSpritesSmall[i-1] = numberSheetSmall.getSubimage((i-1) * spriteSize, 0, spriteSize, spriteSize);
        }
    }

    /**
     * Import the images to do with numbers
     * @param path - path to image
     * @return - image
     */
    private BufferedImage importImg(String path) {
        InputStream is = getClass().getResourceAsStream(path+".png");
        try {
            return ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * This function converts an integer into a sprite image. There are separate
     * styling for each type of number, such as small numbers having a smaller gap, and the
     * gold numbers x position being the last position for the number. Gold also has
     * leading 0's to display.
     * @param g - graphics object
     * @param number - number to convert to a sprite
     * @param x - x position to display the numbers at
     * @param y - y position to display the numbers at
     */
    public void renderNumber(Graphics g, int number, int x, int y) {
        String numberStr = (isGold) ? String.format("%07d", number) : Integer.toString(number);
        int offSetValue = goldUnit.getWidth() * 6;
        int offsetX = x - ((numberStr.length() * offSetValue) + offSetValue);
        BufferedImage[] numberSpritesToUse = (isGold) ? numberSpritesGold : (isSmall) ? numberSpritesSmall : numberSprites;
        int offSetXSmall = x;
        int regularNumberOffset = offSetValue - 20;
        int smallNumberOffset = offSetValue - 65;

        if(isGold) {
            g.drawImage(goldUnit, offsetX, y, goldUnit.getWidth() * 6, goldUnit.getHeight() * 6, null);
            offsetX += offSetValue;
        }
        if(isSmall) {
            for (char c : numberStr.toCharArray()) {
                int digit = c - '0';  // Convert the char digit to an integer (e.g., '1' -> 1)
                g.drawImage(numberSpritesSmall[digit], offSetXSmall, y, numberSpritesSmall[digit].getWidth() * 6,
                        numberSpritesSmall[digit].getHeight() * 6, null);  // Draw the corresponding digit sprite
                offSetXSmall += smallNumberOffset;  // Move the offset to the right for the next digit
            }
        }
        else {
            for (char c : numberStr.toCharArray()) {
                int digit = c - '0';  // Convert char digit to an integer
                g.drawImage(numberSpritesToUse[digit], offsetX, y, numberSpritesToUse[digit].getWidth() * 6,
                        numberSpritesToUse[digit].getHeight() * 6, null);  // Draw the corresponding digit sprite
                offsetX += (isGold) ? offSetValue : regularNumberOffset;  // Adjust offset based on type
            }
        }
    }
}
