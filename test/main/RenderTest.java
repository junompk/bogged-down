package main;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import scenes.Menu;
import scenes.Playing;
import scenes.Settings;

import java.awt.Graphics;

import static org.junit.jupiter.api.Assertions.*;

class RenderTest {
    /**
     * Test the render functionality as best I can
     */

    private Render render;
    private TestGame game;
    private Graphics graphics;

    @BeforeEach
    void setUp() {
        // Instantiate the TestGame, which includes Menu, Playing, and Settings
        game = new TestGame();
        render = new Render(game);
    }

    @Test
    void testRenderMenuState() {
        // Reference renderCalled to check if menu state has been rendered
        GameStates.SetGameState(GameStates.MENU);
        render.render(graphics);

        assertTrue(game.getMenu().renderCalled, "Menu render should be called.");
        assertFalse(game.getPlaying().renderCalled, "Playing render should not be called.");
        assertFalse(game.getSettings().renderCalled, "Settings render should not be called.");
    }

    @Test
    void testRenderPlayingState() {
        // Reference renderCalled to check if playing state has been rendered
        GameStates.SetGameState(GameStates.PLAYING);
        render.render(graphics);

        assertTrue(game.getPlaying().renderCalled, "Playing render should be called.");
        assertFalse(game.getMenu().renderCalled, "Menu render should not be called.");
        assertFalse(game.getSettings().renderCalled, "Settings render should not be called.");
    }

    class TestGame extends Game {
        // Test extension with getters for subclasses
        private TestMenu menu = new TestMenu();
        private TestPlaying playing = new TestPlaying();
        private TestSettings settings = new TestSettings();

        public TestMenu getMenu() { return menu; }
        public TestPlaying getPlaying() { return playing; }
        public TestSettings getSettings() { return settings; }
    }


    class TestMenu extends Menu {
        boolean renderCalled = false;

        /**
         * The constructor for menu which imports the background image and initializes the buttons.
         */
        public TestMenu() {
            super(game);
        }

        public void render(Graphics g) {
            renderCalled = true;
        }
    }

    class TestPlaying extends Playing {
        /**
         * Test the playing game state has been called
         */
        boolean renderCalled = false;

        /**
         * Constructor for playing scene which references the class and imports the shop, player, and frame
         * images. This class also loads a save file.
         */
        public TestPlaying() {
            super(game);
        }

        public void render(Graphics g) {
            renderCalled = true;
        }
    }

    class TestSettings extends Settings {
        boolean renderCalled = false;

        /**
         * Constructor for settings scene which references the class and imports the image to be displayed.
         */
        public TestSettings() {
            super(game);
        }

        public void render(Graphics g) {
            renderCalled = true;
        }
    }
}
