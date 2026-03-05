package se.liu.flappybird.states;

import java.awt.Graphics;
import java.awt.event.KeyEvent;

/**
 * Interface for gamestats
 */
public interface GameState {
    /**
     * Uppdates gamestate
     */
    void update(double deltaTime);

    /**
     * Draws current state
     *
     * @param g Graphics object to draw on
     */
    void render(Graphics g);

    /**
     * Handels keypresses
     *
     * @param e KeyEvent from keypresses
     */
    void handleInput(KeyEvent e);
}