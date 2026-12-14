package ui;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

/**
 * This class creates and manages a button to be displayed on screen. The buttons have boundaries to be referenced
 * when determining if the mouse is within the bounds or the button is clicked.
 */
public class Button {
    int x;
    int y;
    private int width;
    private int height;
    String buttonpath;
    private BufferedImage img;
    private BufferedImage imgAlt;
    public boolean mouseOver;

    private Rectangle bounds;

    /**
     * Constuctor for the button object include a string path to the sprite, and the x and y coordinates of the button.
     * @param path - path to button sprite
     * @param x - x coordinate of the button on screen
     * @param y - y coordinate of the button on screen
     */
    public Button(String path, int x, int y) {
        this.buttonpath = path;
        this.x = x;
        this.y = y;

        importImg(buttonpath);
        initBounds();
    }


    /**
     * Function to calculate the boundaries of the button by creating a rectangle using the sprite width and height,
     * and the width and height of the screen.
     */
    private void initBounds() {
        width = img.getWidth() * 6; // zoom x6 because pixels are 320x180
        height = img.getHeight() * 6; // zoom x6
        this.bounds = new Rectangle(x - (width / 2), y - (height / 2), width, height);
    }

    /**
     * Function to draw the button on screen
     * @param g - graphics object
     */
    public void draw(Graphics g) {
        drawBody(g);
    }

    /**
     * Function to change the button displayed based on if the mouse is hovering over the button. The sprite
     * should be the same with darker coloring.
     * @param g - graphics object
     */
    private void drawBody(Graphics g) {
        if(mouseOver) {
            g.drawImage(imgAlt, x - (width / 2), y - (height / 2), width, height, null);
        }
        else {
            g.drawImage(img, x - (width / 2), y - (height / 2), width, height, null);
        }
    }

    /**
     * Set the boolean for mouseover when a mouseover event is within the bounds of the button
     * @param mouseOver - boolean to change the state of the mouseover event
     */
    public void setMouseOver(boolean mouseOver) {
        this.mouseOver = mouseOver;
    }

    /**
     * Get the bounds of the button
     * @return - boundary of the button
     */
    public Rectangle getBounds() {
        return bounds;
    }

    /**
     * Import the button and it's alternate image using the path provided.
     * @param buttonpath - string path to reference for retrieval of the button sprites
     */
    private void importImg(String buttonpath) {
        InputStream is1 = getClass().getResourceAsStream(buttonpath+".png");
        InputStream is2 = getClass().getResourceAsStream(buttonpath+"_alt.png");
        try {
            img = ImageIO.read(is1);
            imgAlt = ImageIO.read(is2);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
