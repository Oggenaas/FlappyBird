package se.liu.flappybird.gameobjects;

import java.awt.*;

/**
 * Represents a bird in the Flappy Bird game.
 * The bird can jump, fall and collide with ground
 */
public class Bird extends GameObject implements Collidable
{
    private static final double GRAVITY = 1200.0;   
    private static final double JUMP_STRENGTH = -400; 
    private static final double INITIAL_SPEED_Y = 0.0;

    private double speedY = INITIAL_SPEED_Y;
    private boolean alive = true;
    private int groundLevel;

    /**
     * Creates a bird with given parameters
     *
     * @param img Bilden för fågeln
     * @param startX Start X position
     * @param startY Start Y position
     * @param width Bird width
     * @param height Bird height
     * @param groundLevel Groundlevel
     */
    public Bird(Image img, int startX, double startY, int width, int height, int groundLevel) {
	super(img, startX, startY, width, height);
	this.groundLevel = groundLevel;
    }

    /**
     * Updates bird position aswell as checks if collision with ground
     */
    @Override
    public void update(double deltaTime) {
	speedY += GRAVITY * deltaTime;
	y += speedY * deltaTime;


	y = Math.max(0, y);


	if (y >= groundLevel - height) {
	    y = groundLevel - height;
	    alive = false;
	}
    }

    /**
     * Makes bird jump by setting birds Y movement to negative
     */
    public void jump() {
	if (alive) {
	    speedY = JUMP_STRENGTH;
	}
    }

    /**
     * Checks if bird is alive
     *
     * @return true if bird alive, false if dead
     */
    public boolean isAlive() {
	return alive;
    }

    /**
     * Sets status of Bird
     *
     * @param alive true for alive, false for dead
     */
    public void setAlive(boolean alive) {
	this.alive = alive;
    }

    /**
     * Resets Bird to its starting values
     *
     * @param startX X Cordinate
     * @param startY Y Cordinate
     */
    public void reset(int startX, int startY) {
	x = startX;
	y = startY;
	speedY = INITIAL_SPEED_Y;
	alive = true;
    }

    /**
     * Get Hitbox for bird
     * using a slighly smaller one than the picture
     * @return hitbox
     */
    @Override
    public Rectangle getBounds() {
	return new Rectangle((int)x + 10, (int)y + 10, width - 20, height - 20);
    }

    /**
     * checks if bird is colliding with another object
     *
     * @param other The other object
     * @return true if collision else false
     */
    @Override
    public boolean collidesWith(Collidable other) {
	return getBounds().intersects(other.getBounds());
    }
}