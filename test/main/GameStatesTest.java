package main;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameStatesTest {
    /**
     * Simple tests the game states functionality (getter and setter)
     */

    @Test
    void testDefaultGameStateIsMenu() {
        // Check that the default game state is MENU
        assertEquals(GameStates.MENU, GameStates.gameState, "Default game state should be MENU.");
    }

    @Test
    void testSetGameStateToPlaying() {
        // Set game state to PLAYING and verify the change
        GameStates.SetGameState(GameStates.PLAYING);
        assertEquals(GameStates.PLAYING, GameStates.gameState, "Game state should be set to PLAYING.");
    }

    @Test
    void testSetGameStateToSettings() {
        // Set game state to SETTINGS and verify the change
        GameStates.SetGameState(GameStates.SETTINGS);
        assertEquals(GameStates.SETTINGS, GameStates.gameState, "Game state should be set to SETTINGS.");
    }

    @Test
    void testSetGameStateToMenu() {
        // Set game state to MENU and verify the change
        GameStates.SetGameState(GameStates.MENU);
        assertEquals(GameStates.MENU, GameStates.gameState, "Game state should be set to MENU.");
    }
}
