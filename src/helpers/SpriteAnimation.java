package helpers;

// Class responsibilities:
// Load a sprite sheet from a file
// Extract 64x64 frames
// play frames sequentially
// controls animation speed (frames/second)
// looping or playing once
// starting/stopping/resetting animations
// drawing at a screen position and size


import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class SpriteAnimation {

    private BufferedImage[] frames;

    private int currentFrame = 0;
    private long frameDuration;
    private long lastFrameTime;

    private boolean playing = true;
    private boolean looping;
    private boolean finished = false;

    public SpriteAnimation(
            String filePath,
            int frameWidth,
            int frameHeight,
            double fps,
            boolean looping
    ) {
        if (fps <= 0 || frameWidth <= 0 || frameHeight <= 0) {
            throw new IllegalArgumentException("Invalid animation settings.");
        }

        this.frameDuration = (long)(1_000_000_000.0 / fps);
        this.looping = looping;

        loadFrames(filePath, frameWidth, frameHeight);
        lastFrameTime = System.nanoTime();
    }

    private void loadFrames(
            String filePath,
            int frameWidth,
            int frameHeight
    ) {
        try {
            BufferedImage sheet = ImageIO.read(new File(filePath));

            if (sheet == null) {
                throw new IOException("Unsupported or invalid image.");
            }

            if (sheet.getWidth() % frameWidth != 0 ||
                    sheet.getHeight() % frameHeight != 0) {
                throw new IOException(
                        "Sprite sheet dimensions must be divisible by frame size."
                );
            }

            int columns = sheet.getWidth() / frameWidth;
            int rows = sheet.getHeight() / frameHeight;

            frames = new BufferedImage[columns * rows];

            int index = 0;

            for (int row = 0; row < rows; row++) {
                for (int col = 0; col < columns; col++) {

                    frames[index++] = sheet.getSubimage(
                            col * frameWidth,
                            row * frameHeight,
                            frameWidth,
                            frameHeight
                    );
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Could not load animation: " + filePath, e
            );
        }
    }

    public void update() {

        if (!playing || finished) {
            return;
        }

        long now = System.nanoTime();
        long elapsed = now - lastFrameTime;

        if (elapsed < frameDuration) {
            return;
        }

        long framesToAdvance = elapsed / frameDuration;
        lastFrameTime += framesToAdvance * frameDuration;

        if (looping) {
            currentFrame = (int)(
                    (currentFrame + framesToAdvance) % frames.length
            );
        } else {

            int remaining = frames.length - 1 - currentFrame;

            if (framesToAdvance >= remaining) {
                currentFrame = frames.length - 1;
                finished = true;
                playing = false;
            } else {
                currentFrame += (int) framesToAdvance;
            }
        }
    }

    public void draw(Graphics g, int x, int y, int width, int height) {
        g.drawImage(
                frames[currentFrame],
                x, y, width, height, null
        );
    }

    public void play() {
        playing = true;
        finished = false;
        lastFrameTime = System.nanoTime();
    }

    public void pause() {
        playing = false;
    }

    public void reset() {
        currentFrame = 0;
        finished = false;
        lastFrameTime = System.nanoTime();
    }

    public void stop() {
        playing = false;
        reset();
    }

    public boolean isFinished() {
        return finished;
    }

    public int getCurrentFrame() {
        return currentFrame;
    }

    public int getFrameCount() {
        return frames.length;
    }
}

