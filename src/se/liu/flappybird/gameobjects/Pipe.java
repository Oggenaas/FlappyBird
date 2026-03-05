package se.liu.flappybird.gameobjects;

import java.awt.*;
import java.util.List;

/**
 * Represents pipes in the flappy bird game
 */
public class Pipe extends GameObject implements Collidable
{
    private boolean passed = false;
    private static final double VERTICAL_OFFSET = 4.0;
    private static final double RANDOM_VARIATION = 2.0;
    /**
     * Creates one pipe based on parameters.
     *
     * @param img Picture of pipe
     * @param x X position
     * @param y Y position
     * @param width Width of pipe
     * @param height Height of pipe
     */
    public Pipe(Image img, double x, double y, int width, int height) {
	super(img, x, y, width, height);
    }

    /**
     * Updates pipes
     */
    @Override
    public void update(double deltaTime) {
    }

    /**
     * Creates two new pipe based on parameters
     *
     * @param pipes List to add pipes to
     * @param topPipeImg Image of top pipe
     * @param bottomPipeImg Image of bottom pipe
     * @param pipeX X-position
     * @param pipeY Y-position
     * @param pipeWidth Width
     * @param pipeHeight Height
     * @param pipeOpening Opening between pipes
     */
    public static void placePipes(List<GameObject> pipes, Image topPipeImg, Image bottomPipeImg,
				  int pipeX, int pipeY, int pipeWidth, int pipeHeight, int pipeOpening) {
	int randomY = (int)(pipeY - pipeHeight / VERTICAL_OFFSET - Math.random() * (pipeHeight / RANDOM_VARIATION));

	Pipe upperPipe = new Pipe(topPipeImg, pipeX, randomY, pipeWidth, pipeHeight);
	pipes.add(upperPipe);

	Pipe lowerPipe = new Pipe(bottomPipeImg, pipeX, randomY + pipeHeight + pipeOpening, pipeWidth, pipeHeight);
	pipes.add(lowerPipe);
    }

    /**
     * checks if pipe is passed
     *
     * @return true if passed else false
     */
    public boolean isPassed() {
	return passed;
    }

    /**
     * Sets passed status for pipe.
     *
     * @param passed true if passed else false
     */
    public void setPassed(boolean passed) {
	this.passed = passed;
    }

    /**
     * Get hitbox of pipe
     *
     * @return hitbox
     */
    @Override
    public Rectangle getBounds() {
	return new Rectangle((int)x, (int)y, width, height);
    }

    /**
     * Checks if pipe is colliding with another object
     *
     * @param other The other object
     * @return true if collision else false
     */
    @Override
    public boolean collidesWith(Collidable other) {
	return getBounds().intersects(other.getBounds());
    }
}