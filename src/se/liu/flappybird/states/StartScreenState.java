package se.liu.flappybird.states;

import se.liu.flappybird.gameobjects.Bird;
import se.liu.flappybird.game.GameDrawer;
import se.liu.flappybird.game.GameLogic;

import java.awt.Graphics;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.KeyEvent;

/**
 * Represents the start screen of the game.
 */
public class StartScreenState implements GameState
{
    private GameLogic gameLogic;
    private GameDrawer gameDrawer;
    private String username;

    /**
     * Creates a new start screen.
     *
     * @param gameLogic game logic
     * @param gameDrawer game drawer
     * @param username username
     */
    public StartScreenState(GameLogic gameLogic, GameDrawer gameDrawer, String username) {
	this.gameLogic = gameLogic;
	this.gameDrawer = gameDrawer;
	this.username = username;
    }

    /**
     * The start screen does not require any update logic.
     */
    @Override
    public void update(double deltaTime) {
    }

    /**
     * Renders the background, bird, start message, and username.
     *
     * @param g Graphics object used for drawing
     */
    @Override
    public void render(Graphics g) {

	g.drawImage(gameDrawer.getBackground(), 0, 0, gameLogic.getWidth(), gameLogic.getHeight(), null);


	Bird bird = gameLogic.getBird();
	g.drawImage(bird.getImage(), (int)bird.getX(), (int)bird.getY(), bird.getWidth(), bird.getHeight(), null);


	g.setColor(Color.WHITE);
	g.setFont(new Font("Times New Roman", Font.BOLD, 38));
	g.drawString("Press SPACE to begin!", 50, 300);


	g.setFont(new Font("Times New Roman", Font.BOLD, 24));
	g.drawString("Player: " + username, 50, 350);
    }

    /**
     * Starts the game when the player presses SPACE.
     *
     * @param e The key event to handle
     */
    @Override
    public void handleInput(KeyEvent e) {
	if (e.getKeyCode() == KeyEvent.VK_SPACE) {
	    gameLogic.startGame();
	}
    }
}
