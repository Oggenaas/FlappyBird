package se.liu.flappybird.gameobjects;

import java.awt.Rectangle;

/**
 * Interface for objects that can collide
 */
public interface Collidable {
    /**
     * Checks if This object collides with That object
     *
     * @param other The other object
     * @return true if collision otherwise false
     */
    boolean collidesWith(Collidable other);

    /**
     * Gets collision square for objects
     *
     * @return Rectangle that represents hitbox
     */
    Rectangle getBounds();
}