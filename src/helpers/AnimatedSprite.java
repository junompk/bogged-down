package helpers;

import java.awt.Graphics;
import java.util.EnumMap;
import java.util.Map;

public class AnimatedSprite {

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        UP_LEFT,
        UP_RIGHT,
        DOWN_LEFT,
        DOWN_RIGHT
    }

    private SpriteAnimation idleAnimation;

    private EnumMap<Direction, SpriteAnimation> walkAnimations =
            new EnumMap<>(Direction.class);

    private SpriteAnimation currentAnimation;

    private Direction currentDirection = Direction.DOWN;

    private boolean moving = false;

    public AnimatedSprite(
            String idlePath,
            Map<Direction, String> walkPaths,
            int frameWidth,
            int frameHeight,
            double fps
    ) {

        idleAnimation = new SpriteAnimation(
                idlePath,
                frameWidth,
                frameHeight,
                fps,
                true
        );

        for (Direction direction : Direction.values()) {

            String path = walkPaths.get(direction);

            if (path == null) {
                throw new IllegalArgumentException(
                        "Missing walking animation: " + direction
                );
            }

            walkAnimations.put(
                    direction,
                    new SpriteAnimation(
                            path,
                            frameWidth,
                            frameHeight,
                            fps,
                            true
                    )
            );
        }

        currentAnimation = idleAnimation;
    }

    public void setMovement(double dx, double dy) {

        // No movement: switch to idle.
        if (Math.abs(dx) < 0.001 && Math.abs(dy) < 0.001) {

            if (moving) {
                moving = false;
                currentAnimation = idleAnimation;
                idleAnimation.reset();
            }

            return;
        }

        moving = true;

        Direction newDirection = getDirection(dx, dy);

        // Only switch animation when direction changes.
        if (newDirection != currentDirection ||
                currentAnimation == idleAnimation) {

            currentDirection = newDirection;

            currentAnimation = walkAnimations.get(newDirection);

            currentAnimation.reset();
            currentAnimation.play();
        }
    }

    private Direction getDirection(double dx, double dy) {

        double angle = Math.toDegrees(Math.atan2(dy, dx));

        if (angle >= -22.5 && angle < 22.5) {
            return Direction.RIGHT;
        }

        if (angle >= 22.5 && angle < 67.5) {
            return Direction.DOWN_RIGHT;
        }

        if (angle >= 67.5 && angle < 112.5) {
            return Direction.DOWN;
        }

        if (angle >= 112.5 && angle < 157.5) {
            return Direction.DOWN_LEFT;
        }

        if (angle >= 157.5 || angle < -157.5) {
            return Direction.LEFT;
        }

        if (angle >= -157.5 && angle < -112.5) {
            return Direction.UP_LEFT;
        }

        if (angle >= -112.5 && angle < -67.5) {
            return Direction.UP;
        }

        return Direction.UP_RIGHT;
    }

    public void update() {
        currentAnimation.update();
    }

    public void draw(
            Graphics g,
            int x,
            int y,
            int width,
            int height
    ) {
        currentAnimation.draw(g, x, y, width, height);
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }

    public boolean isMoving() {
        return moving;
    }
}