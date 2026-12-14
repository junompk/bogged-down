package ui;

import java.awt.image.BufferedImage;

/**
 * This class represents a patron sprite and corresponding dialog (unimplemented)
 * In the future this will be expanded to include dialog options for each patron.
 */
public class Patron {
    BufferedImage sprite;
    private String selectedDialog;

    /**
     * Assign patron sprite and generate a random dialog option from a list of options
     * @param image - sprite of patron
     * @param dialogOptions - list of dialog options for that patron
     */
    public Patron(BufferedImage image, String[] dialogOptions) {
        this.sprite = image;
        if (dialogOptions!=null) {
            int randomDialogIndex = (int) Math.random() * dialogOptions.length;
            this.selectedDialog = dialogOptions[randomDialogIndex];
        }
    }

    /**
     * Get the sprite image of the patron (used in playing screen)
     * @return - image of patron
     */
    public BufferedImage getSprite() {
        return sprite;
    }

    // Unimplemented but returns the dialog option
    public String getSelectedDialog() {
        return selectedDialog;
    }
}
