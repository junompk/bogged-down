package scenes;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public interface SceneMethods {
    /**
     * Interface to manage the various game scenes
     * Each game scene must have the function render with parameter Graphics, mouse clicked event, and
     * mouse moved event.
     */
    public void render(Graphics g);
    public void mouseClicked(int x, int y);
    public void mouseMoved(int x, int y);
    public void keyPressed(KeyEvent e);
    public BufferedImage importImg(String path);
}
