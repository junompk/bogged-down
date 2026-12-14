package scenes;

import main.Game;

import java.awt.*;
import java.awt.image.BufferedImage;

public abstract class GameScene {
    /**
     * Abstract class to represent a GameScene.
     * Declares the Game class and allows a getter so sub scenes may retrieve the game obj.
     */
    private Game game;
    public GameScene(Game game) {
        this.game = game;
    }
    public Game getGame() {
        return game;
    }
    public abstract void render(Graphics g);
    public abstract BufferedImage importImg(String path);
}
