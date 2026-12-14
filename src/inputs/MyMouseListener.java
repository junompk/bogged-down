package inputs;

import main.Game;
import main.GameStates;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class MyMouseListener implements MouseListener, MouseMotionListener {
    private Game game;

    public MyMouseListener(Game game) {
        this.game = game;
    }

    /**
     * Overwrites MouseListener and MouseMotionListener class methods to manage
     * interactions with the mouse, and it's effect on the game.
     * @param e the event to be processed
     */

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            switch (GameStates.gameState) {
                case PLAYING:
                    if(GameStates.gameState.isInventoryOpen()) {
                        game.getInventory().mouseClicked(e.getX(), e.getY());
                    }
                    else {
                        game.getPlaying().mouseClicked(e.getX(), e.getY());
                    }
                    break;
                case MENU:
                    if(GameStates.gameState.isSaveFilesOpen()) {
                        game.getSaveFileLoader().mouseClicked(e.getX(), e.getY());
                    }
                    else {
                        game.getMenu().mouseClicked(e.getX(), e.getY());
                    }
                    break;
                case SETTINGS:
                    break;
                case SMITHINGGAME:
                    game.getSmithingGame().mouseClicked(e.getX(), e.getY());
                    break;
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        switch (GameStates.gameState) {
            case PLAYING:
                if(GameStates.gameState.isInventoryOpen()) {
                    game.getInventory().mouseMoved(e.getX(), e.getY());
                }
                else {
                    game.getPlaying().mouseMoved(e.getX(), e.getY());
                }
                break;
            case MENU:
                if(GameStates.gameState.isSaveFilesOpen()) {
                    game.getSaveFileLoader().mouseMoved(e.getX(), e.getY());
                }
                else {
                    game.getMenu().mouseMoved(e.getX(), e.getY());
                }
                break;
            case SETTINGS:
                break;
            case SMITHINGGAME:
                game.getSmithingGame().mouseMoved(e.getX(), e.getY());
        }
    }
}
