package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    /**
     * Simple tests for the game functionality including setup and initialization
     */

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game(); // Create a new instance of the Game class before each test
    }

    @Test
    void testRenderInitialization() {
        assertNotNull(game.getRender(), "Render should be initialized and not null.");
    }

    @Test
    void testMenuInitialization() {
        assertNotNull(game.getMenu(), "Menu should be initialized and not null.");
    }

    @Test
    void testCharacterInfoInitialization() {
        assertNotNull(game.getCharacterInfo(), "Character scene should be initialized");
    }

    @Test
    void testInventoryInitialization() {
        assertNotNull(game.getInventory(), "Inventory scene should be initialized");
    }

    @Test
    void testPlayingInitialization() {
        assertNotNull(game.getPlaying(), "Playing scene should be initialized and not null.");
    }

    @Test
    void testSettingsInitialization() {
        assertNotNull(game.getSettings(), "Settings should be initialized and not null.");
    }

}
