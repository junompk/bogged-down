package main;

import java.awt.*;

public class Render {
    /**
     * Render class manages which GameScreen to render based on the enums declared
     * in GameStates.
     */
    private Game game;


    public Render(Game game) {
        this.game = game;
    }

    /**
     * Manages which screen to render using the GameState enums, these are triggered by keyboard presses
     * and mouse clicks on buttons. More will be added soon.
     * @param g - Graphics object created by
     */
    public void render(Graphics g) {
        switch(GameStates.gameState) {
            case MENU:
                game.getMenu().render(g);
                break;
            case PLAYING:
                game.getPlaying().render(g);
                break;
            case SETTINGS:
                game.getSettings().render(g);
                break;
            case SMITHINGGAME:
                game.getSmithingGame().render(g);
                break;
            case INVENTORY:
                game.getInventory().render(g);
        }
    }

}
