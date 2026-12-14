package ui;

import java.awt.image.BufferedImage;

/**
 * This class represents an item in the user's inventory. Each item has paramaters such as
 * name, quality, goldvalue, experience granted, and 3 images. Each image has a different use.
 * The quality image is displayed when the smithing game is completed, the inventory image is the
 * sprite as it is shown in the user's inventory, and the hover image is the stats of the item
 * and is displayed when the user hovers over the inventory image.
 */
public class ItemInfo {
    private final String itemName;
    private final String quality;
    private final int goldValue;
    private final int experienceGranted;
    private final BufferedImage qualityImage;
    private final BufferedImage inventoryImage;
    private final BufferedImage hoverImage;

    /**
     * Assign variables to the item
     * @param itemName - name of item
     * @param quality - quality of item
     * @param goldValue - gold value of item
     * @param experienceGranted - experience granted on creation
     * @param qualityImage - image to be displayed in smithing minigame when created
     * @param inventoryImage - image to be displayed as an inventory slot
     * @param hoverImage - image to be displayed when hovering over inventory slot
     */
    public ItemInfo(String itemName, String quality, int goldValue, int experienceGranted,
                    BufferedImage qualityImage, BufferedImage inventoryImage, BufferedImage hoverImage) {
        this.itemName = itemName;
        this.quality = quality;
        this.goldValue = goldValue;
        this.experienceGranted = experienceGranted;
        this.qualityImage = qualityImage;
        this.inventoryImage = inventoryImage;
        this.hoverImage = hoverImage;
    }

    /**
     * Getters for each variable
     */

    public String getQuality() {
        return quality;
    }

    public int getGoldValue() {
        return goldValue;
    }

    public int getExperienceGranted() {
        return experienceGranted;
    }

    public BufferedImage getQualityImage() {
        return qualityImage;
    }

    public String getItemName() {
        return itemName;
    }

    public BufferedImage getInventoryImage() {
        return inventoryImage;
    }

    public BufferedImage getHoverImage() {
        return hoverImage;
    }
}
