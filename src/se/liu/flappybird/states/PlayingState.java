package se.liu.flappybird.states;

import se.liu.flappybird.gameobjects.Bird;
import se.liu.flappybird.gameobjects.EntityManager;
import se.liu.flappybird.game.GameDrawer;
import se.liu.flappybird.game.GameLogic;
import se.liu.flappybird.gameobjects.Pipe;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 * Represents the active gameplay state.
 */
public class PlayingState implements GameState
{
    private GameLogic gameLogic;
    private GameDrawer gameDrawer;
    private EntityManager entityManager;
    private Bird bird;
    private double playerScore = 0.0;
    private static final double SCORE_VALUE = 0.5;
    private static final int SPEED_X = -4;

    /**
     * Creates a new active gameplay state.
     *
     * @param gameLogic game logic
     * @param gameDrawer game drawer
     * @param entityManager entity manager
     * @param bird the bird
     */
    public PlayingState(GameLogic gameLogic, GameDrawer gameDrawer, EntityManager entityManager, Bird bird) {
	this.gameLogic = gameLogic;
	this.gameDrawer = gameDrawer;
	this.entityManager = entityManager;
	this.bird = bird;
    }
    /**
     * Updates the game logic for this state.
     * This includes moving pipes, checking collisions, and updating the score.
     */
    @Override
    public void update(double deltaTime) {

	entityManager.update(deltaTime);


	if (!bird.isAlive()) {
	    gameLogic.gameOver(playerScore);
	    return;
	}

	List<Pipe> pipes = entityManager.getEntitiesByType(Pipe.class);
	for (Pipe pipe : pipes) {

	    double pipeSpeedPerSecond = SPEED_X * 60;
	    pipe.setX(pipe.getX() + pipeSpeedPerSecond * deltaTime);



	    if (!pipe.isPassed() && bird.getX() > pipe.getX() + pipe.getWidth()) {
		pipe.setPassed(true);
		playerScore += SCORE_VALUE;
		gameLogic.updateDifficulty(playerScore);
	    }


	    if (bird.collidesWith(pipe)) {
		bird.setAlive(false);
		gameLogic.gameOver(playerScore);
		return;
	    }
	}


	for (Pipe pipe : pipes) {
	    if (pipe.getX() + pipe.getWidth() < 0) {
		entityManager.removeEntity(pipe);
	    }
	}
    }
    /**
     * Renders all game objects and the current score.
     *
     * @param g The Graphics context used for drawing
     */
    @Override
    public void render(Graphics g) {

	g.drawImage(gameDrawer.getBackground(), 0, 0, gameLogic.getWidth(), gameLogic.getHeight(), null);

	entityManager.render(g);

	gameDrawer.drawScore(g, playerScore);
    }
    /**
     * Handels input events. Pressing SPACE makes the bird jump.
     *
     * @param e The key event to handle
     */
    @Override
    public void handleInput(KeyEvent e) {
	if (e.getKeyCode() == KeyEvent.VK_SPACE) {
	    bird.jump();
	}
    }

    /**
     * Returns the player's current score.
     *
     * @return The score
     */
    public double getPlayerScore() {
	return playerScore;
    }

    /**
     * Resets the player's score to zero.
     */
    public void resetScore() {
	playerScore = 0.0;
    }
}