package inputs;

import main.Game;
import main.GameStates;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import static main.GameStates.*;

public class KeyboardListener implements KeyListener {
    /**
     * Overwrites KeyboardListener class methods to manage which state the
     * game is in.
     */
    Game game;

    public KeyboardListener(Game game) {
        this.game = game;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // User selects Q on any screen and the game will close
        if (e.getKeyCode() == KeyEvent.VK_Q) {
            System.exit(0);
        }
        else {
            switch(GameStates.gameState) {
                case PLAYING:
                    if(GameStates.gameState.isInventoryOpen()) {
                        game.getInventory().keyPressed(e);
                    }
                    else {
                        game.getPlaying().keyPressed(e);
                    }
                    break;
                case MENU:
                    if(gameState.isSaveFilesOpen()) {
                        game.getSaveFileLoader().keyPressed(e);
                    }
                    else {
                        game.getMenu().keyPressed(e);
                    }
                    break;
                case SETTINGS:
                    break;
                case SMITHINGGAME:
                    break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
