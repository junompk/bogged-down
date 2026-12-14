package scenes;

import main.Game;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SmithingGameTest {

    private Game mockGame;
    private SmithingGame smithingGame;

    @BeforeEach
    public void setUp() {
        mockGame = new Game(); // You might want to mock this or use a simple stub depending on your needs
        smithingGame = new SmithingGame(mockGame);
    }

    @Test
    public void testInitialization() {
        assertNotNull(smithingGame); // Ensure the game instance is created
    }

    @Test
    public void testStartGame() {
        smithingGame.startGame();

        // Check if the game state is started
        assertTrue(smithingGame.gameStarted); // Ensure the game has started
        assertNotNull(smithingGame.timer); // Ensure the timer has been initialized
    }


    @Test
    public void testHandleGameOverClick() {
        // Simulate a game-over scenario and clicking the "add" button
        smithingGame.gameStarted = false; // Set game over
        smithingGame.handleGameOverClick(1300, 1050); // Coordinates inside "add" button bounds
    }
}
