package scenes;

import main.Game;
import main.GameStates;
import ui.ItemInfo;
import ui.SaveFileManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;

import static main.GameStates.gameState;

/**
 * This scene represents the players inventory. The inventory holds 3 tabs, the 1st for slots, the second for
 * skill progression (unused currently), and the 3rd for managing a players save file.
 */
public class Inventory extends GameScene implements SceneMethods {
    BufferedImage inventoryBackground;
    private final BufferedImage emptySlot;
    private final int inventoryWidth;
    private final int inventoryHeight;
    private int inventoryX, inventoryY;
    private int mouseX = -1, mouseY = -1;  // Store the mouse position
    private ItemInfo hoveredItem = null;  // Store the hovered item

    private final ItemInfo[] inventorySlots = new ItemInfo[12];
    private static final int SLOT_WIDTH = 96;  // Width of a single inventory slot
    private static final int SLOT_HEIGHT = 96; // Height of a single inventory slot
    private static final int SLOT_MARGIN = 10; // Margin between inventory slots
    private static final int NUM_COLUMNS = 3;  // Number of columns in the inventory grid
    private static final int LEFT_MARGIN = 42;   // Margin from the left edge of the background
    private static final int TOP_MARGIN = 155; // Margin from the center of the background (to keep items in the left half)

    private static final String[] INVENTORY_PAGES = {
            "/inventory_page1.png",
            "/inventory_page2.png",
            "/inventory_page3.png"
    };
    private int currentPage = 0;
    private SaveFileManager saveFileManager;
    private static final int SCALE_FACTOR = 6;


    /**
     * The constructor loads the inventory page sprite and initializes the boundaries.
     * @param game
     */
    public Inventory(Game game) {
        super(game);
        loadInventoryPage();
        emptySlot = importImg("/inventory_slots/empty.png");
        inventoryWidth = inventoryBackground.getWidth() * SCALE_FACTOR;
        inventoryHeight = inventoryBackground.getHeight() * SCALE_FACTOR;
    }

    /**
     * Imports the image to be rendered for the currently active inventory tab.
     */
    private void loadInventoryPage() {
        inventoryBackground = importImg(INVENTORY_PAGES[currentPage]);
    }

    /**
     * Loads the save game slots by initializing the saveFileManager class.
     */
    public void loadSaveSlots() {
        // Triggered when playing starts
        inventoryX = (getGame().getWidth() - inventoryWidth) / 2;
        inventoryY = (getGame().getHeight() - inventoryHeight) / 2;

        saveFileManager = new SaveFileManager(getGame(), inventoryX, inventoryY, true, true);
    }

    /**
     * Add an item to the inventory using its item info.
     * @param item - Item info to be added, includes name, quality, value, experience, and images.
     */
    public void addToInventory(ItemInfo item) {
        for (int i = 0; i < inventorySlots.length; i++) {
            if (inventorySlots[i] == null) {  // If the slot is empty
                inventorySlots[i] = item;     // Add the item to this slot
                break;
            }
        }
    }

    /**
     * Add items to the inventory based on items loaded from a save file.
     * @param savedInventory - items loaded from a save file
     */
    public void loadInventoryFromSave(ItemInfo[] savedInventory) {
        for (int i = 0; i < savedInventory.length; i++) {
            if(savedInventory[i] != null) {
                String itemName = savedInventory[i].getItemName();
                String quality = savedInventory[i].getQuality();
                int gold = savedInventory[i].getGoldValue();
                int experience = savedInventory[i].getExperienceGranted();

                BufferedImage qualityImage = loadQualityImage(quality);
                BufferedImage inventoryImage = loadInventoryImage(itemName, quality);
                BufferedImage hoverImage = loadHoverImage(itemName, quality);

                savedInventory[i] = new ItemInfo(itemName, quality, gold, experience, qualityImage, inventoryImage, hoverImage);
                inventorySlots[i] = savedInventory[i];
            }
            else {
                inventorySlots[i] = null;
            }
        }
    }

    /**
     * Load the hover image for an item in an inventory slot
     * @param itemName - name of item to load hover image of
     * @param quality - quality of item to load hover image of
     * @return - sprite image to be used when a user hovers over the inventory slot
     */
    private BufferedImage loadHoverImage(String itemName, String quality) {
        String path = "/inventory_hover/hover_" +  quality.toLowerCase() + "_" + itemName.toLowerCase() + ".png";
        return importImg(path);
    }

    /**
     * Load the quality image to be displayed when the minigame ends
     * @param quality - quality of the created weapon
     * @return - image to display once the minigame ends to indicate quality
     */
    private BufferedImage loadQualityImage(String quality) {
        String path = "/quality" + "_" + quality.toLowerCase() + ".png";
        return importImg(path);
    }

    /**
     * Load the image to be used in place of an inventory slot.
     * @param itemName - name of item
     * @param quality - quality of item
     * @return - image to be used as inventory slot
     */
    private BufferedImage loadInventoryImage(String itemName, String quality) {
        String path = "/inventory_slots/" + quality.toLowerCase() + "_" + itemName.toLowerCase() + ".png";
        return importImg(path);
    }

    /**
     * Remove an item from the inventory given an index
     * @param index - index of item to remove
     */
    public void removeFromInventory(int index) {
        if (index >= 0 && index < inventorySlots.length) {
            inventorySlots[index] = null;  // Set the slot to null (empty)
        }
    }

    /**
     * DEMO function only - removes the last item from the inventory
     * @return - gold value of the item removed
     */
    public int removeLastItemFromInventory() {
        for (int i = 11; i >= 0; i--) {
            if (inventorySlots[i] != null) {  // If the slot is empty
                int gold = inventorySlots[i].getGoldValue();
                removeFromInventory(i);
                return gold;
            }
        }
        return 0;
    }

    /**
     * Render the background of the inventory and the various images based on current page.
     * @param g - graphics object defined by Sami Shaio, Arthur van Hoff
     */
    @Override
    public void render(Graphics g) {
        g.drawImage(inventoryBackground, inventoryX, inventoryY, inventoryWidth,
                inventoryHeight, null);

        switch (currentPage) {
            case 0:
                renderInventoryPage1(g);
                break;
            case 1:
                renderInventoryPage2(g);
                break;
            case 2:
                saveFileManager.render(g);
                break;
        }
    }

    /**
     * Inventory page 1 contains the inventory slots, this code draws the slots onto the inventory page based
     * on whether the inventory holds an item or not.
     * @param g - graphics object
     */
    private void renderInventoryPage1(Graphics g) {
        // Render each inventory slot's item
        for (int i = 0; i < inventorySlots.length; i++) {
            int col = i % NUM_COLUMNS; // Column in the grid (0-2)
            int row = i / NUM_COLUMNS; // Row in the grid (0-3)

            // Calculate the x, y position for the current slot in the inventory grid
            int slotX = inventoryX + LEFT_MARGIN + col * (SLOT_WIDTH + SLOT_MARGIN) + SLOT_MARGIN;
            int slotY = inventoryY + TOP_MARGIN + row * (SLOT_HEIGHT + SLOT_MARGIN) + SLOT_MARGIN;

            // If the slot contains an item, render it
            ItemInfo item = inventorySlots[i];
            if (item != null) {
                BufferedImage itemImage = item.getInventoryImage(); // Assume ItemInfo has a method `getImage`
                g.drawImage(itemImage, slotX, slotY, SLOT_WIDTH, SLOT_HEIGHT, null);
            } else {
                g.drawImage(emptySlot, slotX, slotY, SLOT_WIDTH, SLOT_HEIGHT, null);
            }
        }

        // If the mouse is hovering over an item, display the hover image below the mouse
        if (hoveredItem != null) {
            BufferedImage hoverImage = hoveredItem.getHoverImage();
            g.drawImage(hoverImage, mouseX, mouseY + 10, hoverImage.getWidth() * 2,
                    hoverImage.getHeight() * 2, null);

        }
    }

    /**
     * This page was to be used as a skill tree, but is currently unimplemented.
     * @param g - graphics object
     */
    private void renderInventoryPage2(Graphics g) {}

    /**
     * Check if the inventory is full
     * @return - true if the inventory is full, false otherwise
     */
    public boolean isInventoryFull() {
        for (ItemInfo item : inventorySlots) {
            if (item == null) {
                return false;
            }
        }
        return true;
    }

    /**
     * Only in the case of a save file clicked, handle the mouse clicked using the saveFileManager class
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseClicked(int x, int y) {
        switch(currentPage) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                saveFileManager.handleMouseClicked(x, y);
                break;
        }
    }

    /**
     * Handle mouse over event on pages 1 and 3.
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    @Override
    public void mouseMoved(int x, int y) {
        switch(currentPage) {
            case 0:
                mouseMovedPage1(x, y);
                break;
            case 1:
                break;
            case 2:
                saveFileManager.handleMouseMoved(x, y);
                break;
        }
    }

    /**
     * Display the hovered image if hovering over an item in the inventory
     * @param x - x position of the mouse
     * @param y - y position of the mouse
     */
    private void mouseMovedPage1(int x, int y) {
        this.mouseX = x;  // Update the mouse position
        this.mouseY = y;

        // Check each slot to see if the mouse is over it
        hoveredItem = null;  // Reset hovered item each time the mouse moves
        for (int i = 0; i < inventorySlots.length; i++) {
            int col = i % NUM_COLUMNS;  // Column in the grid (0-2)
            int row = i / NUM_COLUMNS;  // Row in the grid (0-3)

            // Calculate the x, y position for the current slot in the inventory grid
            int slotX = inventoryX + LEFT_MARGIN + col * (SLOT_WIDTH + SLOT_MARGIN) + SLOT_MARGIN;
            int slotY = inventoryY + TOP_MARGIN + row * (SLOT_HEIGHT + SLOT_MARGIN) + SLOT_MARGIN;

            // Check if the mouse is within the bounds of the current slot
            if (x >= slotX && x <= slotX + SLOT_WIDTH && y >= slotY && y <= slotY + SLOT_HEIGHT) {
                ItemInfo item = inventorySlots[i];
                if (item != null) {
                    // Store the hovered item
                    hoveredItem = item;
                }
                break;  // Exit the loop after finding the hovered item
            }
        }
    }

    /**
     * Handle key presses in the inventory, left and right arrow keys change the page, and 'i'
     * will toggle the inventory. If the user presses 'esc' it will also toggle the inventory.
     * @param e
     */
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_I) {
            gameState.toggleInventory();
            return;
        }
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            // Go to previous page
            currentPage = (currentPage > 0) ? currentPage - 1 : INVENTORY_PAGES.length - 1;
            loadInventoryPage();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            // Go to next page
            currentPage = (currentPage < INVENTORY_PAGES.length - 1) ? currentPage + 1 : 0;
            loadInventoryPage();
        }
        else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            GameStates.gameState.toggleInventory();
        }
    }

    /**
     * Import an image sprite based on it's path
     * @param path - path of image to display
     * @return - Image to display
     */
    @Override
    public BufferedImage importImg(String path) {
        InputStream is = getClass().getResourceAsStream(path);
        try {
            return ImageIO.read(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get the item info of the inventory slots.
     * @return - array of item info
     */
    public ItemInfo[] getInventorySlots() {
        return inventorySlots;
    }
}
