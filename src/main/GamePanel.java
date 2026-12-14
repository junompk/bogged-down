package main;

import helpers.AnimatedSprite;

import javax.swing.*;
import java.awt.*;
import java.util.EnumMap;

public class GamePanel extends JPanel {

    private AnimatedSprite player;

    private int playerX = 100;
    private int playerY = 100;

    public GamePanel() {

        EnumMap<AnimatedSprite.Direction, String> animations =
                new EnumMap<>(AnimatedSprite.Direction.class);

        animations.put(AnimatedSprite.Direction.UP,
                "resources/sprites/player/walk_up.png");

        animations.put(AnimatedSprite.Direction.DOWN,
                "resources/sprites/player/walk_down.png");

        animations.put(AnimatedSprite.Direction.LEFT,
                "resources/sprites/player/walk_left.png");

        animations.put(AnimatedSprite.Direction.RIGHT,
                "resources/sprites/player/walk_right.png");

        animations.put(AnimatedSprite.Direction.UP_LEFT,
                "resources/sprites/player/walk_up_left.png");

        animations.put(AnimatedSprite.Direction.UP_RIGHT,
                "resources/sprites/player/walk_up_right.png");

        animations.put(AnimatedSprite.Direction.DOWN_LEFT,
                "resources/sprites/player/walk_down_left.png");

        animations.put(AnimatedSprite.Direction.DOWN_RIGHT,
                "resources/sprites/player/walk_down_right.png");

        player = new AnimatedSprite(
                "resources/sprites/player/idle.png",
                animations,
                64,
                64,
                10
        );

        Timer timer = new Timer(16, e -> {
            player.update();
            repaint();
        });

        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        player.draw(g, playerX, playerY, 64, 64);
    }
}