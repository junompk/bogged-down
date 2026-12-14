package main;

public enum GameStates {
    /**
     * Creates the game states to be shown to the user, at the moment includes menu state, playing state, and
     * settings state (unused). In the future will include an inventory view (sprite created in resources), and
     * the mini-game views.
     */
    PLAYING, MENU, SETTINGS, SMITHINGGAME, INVENTORY, SAVEFILELOADER;

    public static GameStates gameState = MENU;

    private boolean inventoryOpen = false;
    private boolean saveFilesOpen = false;
    private boolean gamePaused = false;

    public void toggleInventory() {
        inventoryOpen = !inventoryOpen;
        gamePaused = inventoryOpen;
    }

    public void toggleSaveFiles() {
        saveFilesOpen = !saveFilesOpen;
        gamePaused = saveFilesOpen;
    }

    public boolean isSaveFilesOpen() {
        return saveFilesOpen;
    }

    public boolean isInventoryOpen() {
        return inventoryOpen;
    }

    public boolean isGamePaused() {
        return gamePaused;
    }

    /**
     * Function to set the game state on a specific action such as a mouse click
     * @param state - state to display to the user
     */
    public static void SetGameState(GameStates state) {
        gameState = state;
    }
}
