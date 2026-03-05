package se.liu.flappybird.gameobjects;

import java.awt.*;

/**
 * Abstract class for all gameobjects
 * handels shared properties and methods for all objects
 */
public abstract class GameObject {
    protected double x;
    protected double y;
    protected int width;
    protected int height;
    protected Image image;

    /**
     * Creates a new gameobject based on parameters
     *
     * @param image Image for object
     * @param x X-position
     * @param y Y-position
     * @param width Width
     * @param height Height
     */
    public GameObject(Image image, double x, double y, int width, int height) {
	this.image = image;
	this.x = x;
	this.y = y;
	this.width = width;
	this.height = height;
    }

    /**
     * Uppdate objects state
     */
    public abstract void update(double deltaTime);

    /**
     * Draw object on screen
     *
     * @param g Graphics object to draw on
     */
    public void render(Graphics g) {
	g.drawImage(image, (int)x, (int)y, width, height, null);
    }

    /**
     * Gets X value of object
     *
     * @return X
     */
    public double getX() {
	return x;
    }
    /**
     * Sets X value of object
     *
     * @param x X value
     */
    public void setX(double x) {
	this.x = x;
    }
    /**
     * Gets Y value of object
     *
     * @return Y
     */
    public double getY() {
	return y;
    }

    /**
     * Sets Y value of object
     *
     * @param y Y value
     */
    public void setY(double y) {
	this.y = y;
    }

    /**
     * gets width of object
     * @return width of object
     */
    public int getWidth() {
	return width;
    }

    /**
     * gets heigjt of object
     * @return height
     */

    public int getHeight() {
	return height;
    }

    /**
     * Get image of object
     * @return image of object
     */

    public Image getImage() {
	return image;
    }
}