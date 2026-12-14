package ui;

import helpers.LoadSave;
import main.Game;
import java.awt.Graphics;

import static main.GameStates.*;

/**
 * This class manages the save files sprites and logic
 */
public class SaveFileManager {
    private final Button[] saveFileButtons = new Button[3];
    private final Button[] saveFileEmptyButtons = new Button[3];
    private final Button[] saveFileDeleteButtons = new Button[3];
    private final Button[] saveFileLoadButtons = new Button[3];

    private final Game game;
    private final int inventoryX;
    private final int inventoryY;
    private int topMargin; // Adjust as needed
    private int saveSlotXMargin;
    private int saveSlotYMargin;
    private int loadButtonMargin;

    private boolean canSave;
    private boolean canDelete;

    /**
     * Initialize the saveFileManager variables, this can be simplified by combining save and delete booleans
     * @param game - game class
     * @param inventoryX - x boundary of the inventory
     * @param inventoryY - y boundary of the inventory
     * @param canSave - boolean representing if the user can save (no if on menu, yes if on inventory)
     * @param canDelete - boolean representing if the user can delete (no if on menu, yes if on inventory)
     */
    public SaveFileManager(Game game, int inventoryX, int inventoryY, boolean canSave, boolean canDelete) {
        this.game = game;
        this.canSave = canSave;
        alterMargins();
        this.canDelete = canDelete;
        this.inventoryX = inventoryX;
        this.inventoryY = inventoryY;
        loadSaveSlots();
    }

    /**
     * Alter the margins of displaying the save slots if the user is accessing the save slots from the menu or inventory
     */
    private void alterMargins() {
        if(canSave) {
            topMargin = 155;
            saveSlotXMargin = 174;
            saveSlotYMargin = 150;
            loadButtonMargin = 30;
        }
        else {
            topMargin = 100;
            saveSlotXMargin = 150;
            saveSlotYMargin = 120;
            loadButtonMargin = 0;
        }
    }

    /**
     * Load the save slots, if there is no save present, display the empty slot
     */
    public void loadSaveSlots() {
        for (int i = 0; i < 3; i++) {
            String saveFile = "save_file_" + (i + 1);
            int yOffset = inventoryY + topMargin + (i * saveSlotYMargin) + 70;

            if (LoadSave.SaveFileExists(saveFile)) {
                // If save file exists, create save and delete buttons
                saveFileButtons[i] = new Button("/buttons/savefile_button_save" + (i + 1),
                        inventoryX + saveSlotXMargin, yOffset);
                saveFileDeleteButtons[i] = new Button("/buttons/savefile_button_delete",
                        inventoryX + saveSlotXMargin + 160, yOffset - 20);
                saveFileLoadButtons[i] = new Button("/buttons/savefile_button_load",
                        inventoryX + saveSlotXMargin + 160, yOffset + loadButtonMargin);
            } else {
                // If no save file exists, create empty button
                saveFileEmptyButtons[i] = new Button("/buttons/savefile_button_empty",
                        inventoryX + saveSlotXMargin, yOffset);
            }
        }
    }

    /**
     * Render the save buttons based on the booleans assigned at initialization
     * @param g - graphics object
     */
    public void render(Graphics g) {
        // Render the buttons for each save slot
        for (int i = 0; i < 3; i++) {
            Button saveFileButton = saveFileButtons[i];
            Button saveFileEmptyButton = saveFileEmptyButtons[i];
            Button saveFileDeleteButton = saveFileDeleteButtons[i];
            Button saveFileLoadButton = saveFileLoadButtons[i];

            if (saveFileButton != null) {
                saveFileButton.draw(g);
                if(canDelete) {
                    saveFileDeleteButton.draw(g);
                }
                if(canSave) {
                    saveFileLoadButton.draw(g);
                }
            } else if (saveFileEmptyButton != null) {
                saveFileEmptyButton.draw(g);
            }
        }
    }

    public void handleMouseClicked(int x, int y) {
        for (int i = 0; i < 3; i++) {
            Button saveFileButton = saveFileButtons[i];
            Button saveFileEmptyButton = saveFileEmptyButtons[i];
            Button saveFileDeleteButton = saveFileDeleteButtons[i];
            Button saveFileLoadButton = saveFileLoadButtons[i];

            if (saveFileButton != null && saveFileButton.getBounds().contains(x, y)) {
                if(canSave) {
                    game.saveData("save_file_" + (i + 1));
                    loadSaveSlots();
                }
                else {
                    game.loadSaveData("save_file_" + (i + 1));
                    gameState.toggleSaveFiles();
                    SetGameState(PLAYING);
                }

            } else if (saveFileEmptyButton != null && saveFileEmptyButton.getBounds().contains(x, y)) {
                LoadSave.CreateGameSave("save_file_" + (i + 1));
                game.saveData("save_file_" + (i + 1));
                loadSaveSlots();
            } else if (saveFileDeleteButton != null && saveFileDeleteButton.getBounds().contains(x, y) && canDelete) {
                game.deleteSaveData("save_file_" + (i + 1));

                // Update the buttons after deletion
                saveFileButtons[i] = null;
                saveFileDeleteButtons[i] = null;
                saveFileEmptyButtons[i] = new Button("/buttons/savefile_button_empty",
                        inventoryX + saveSlotXMargin, inventoryY + topMargin + (i * 150) + 70);

                loadSaveSlots();  // Reload save slots to refresh the buttons
            } else if (saveFileLoadButton != null && saveFileLoadButton.getBounds().contains(x, y)) {
                game.loadSaveData("save_file_" + (i + 1));
                gameState.toggleInventory();
            }

        }
    }

    public void handleMouseMoved(int x, int y) {
        for (int i = 0; i < 3; i++) {
            Button saveFileButton = saveFileButtons[i];
            Button saveFileEmptyButton = saveFileEmptyButtons[i];
            Button saveFileDeleteButton = saveFileDeleteButtons[i];
            Button saveFileLoadButton = saveFileLoadButtons[i];

            if (saveFileButton != null) {
                saveFileButton.setMouseOver(false);
                if (saveFileButton.getBounds().contains(x, y)) {
                    saveFileButton.setMouseOver(true);
                }
            }

            if (saveFileEmptyButton != null) {
                saveFileEmptyButton.setMouseOver(false);
                if (saveFileEmptyButton.getBounds().contains(x, y)) {
                    saveFileEmptyButton.setMouseOver(true);
                }
            }

            if (saveFileDeleteButton != null && canDelete) {
                saveFileDeleteButton.setMouseOver(false);
                if (saveFileDeleteButton.getBounds().contains(x, y)) {
                    saveFileDeleteButton.setMouseOver(true);
                }
            }

            if (saveFileLoadButton != null) {
                saveFileLoadButton.setMouseOver(false);
                if(saveFileLoadButton.getBounds().contains(x, y)) {
                    saveFileLoadButton.setMouseOver(true);
                }
            }
        }
    }
}
