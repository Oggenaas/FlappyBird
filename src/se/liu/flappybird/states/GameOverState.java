package se.liu.flappybird.states;

import se.liu.flappybird.gameobjects.EntityManager;
import se.liu.flappybird.game.GameDrawer;
import se.liu.flappybird.game.GameLogic;
import se.liu.flappybird.game.Leaderboard;

import java.awt.Graphics;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 * Represents the Game Over screen state.
 */
public class GameOverState implements GameState
{
    private GameLogic gameLogic;
    private GameDrawer gameDrawer;
    private String username;
    private double finalScore;
    private Leaderboard leaderboard;
    private EntityManager entityManager;

    /**
     * Creates a new Game Over screen.
     *
     * @param gameLogic game logic
     * @param gameDrawer game drawer
     * @param username username
     * @param finalScore final score
     * @param leaderboard leaderboard
     */
    public GameOverState(GameLogic gameLogic, GameDrawer gameDrawer, String username,
			 double finalScore, Leaderboard leaderboard) {
	this.gameLogic = gameLogic;
	this.gameDrawer = gameDrawer;
	this.username = username;
	this.finalScore = finalScore;
	this.leaderboard = leaderboard;
	this.entityManager = gameLogic.getEntityManager(); 
    }

    /**
     * Not needed for the Game Over screen.
     */
    @Override
    public void update(double deltaTime) {
    }
    /**
     * Renders the Game Over screen, including the background, final game state,
     * overlay, final score, and leaderboard.
     *
     * @param g The Graphics context to draw on
     */
    @Override
    public void render(Graphics g) {

	g.drawImage(gameDrawer.getBackground(), 0, 0, gameLogic.getWidth(), gameLogic.getHeight(), null);


	entityManager.render(g);


	g.setColor(new Color(0, 0, 0, 150));
	g.fillRect(0, 0, gameLogic.getWidth(), gameLogic.getHeight());


	g.setColor(Color.WHITE);
	g.setFont(new Font("Times New Roman", Font.BOLD, 32));
	g.drawString("Game Over, " + username + "!", 10, 35);
	g.drawString("Score: " + (int) finalScore, 10, 75);
	g.drawString("Press R to Restart", 10, 115);


	List<String> topPlayerScores = leaderboard.getLeaderboardScores(10);
	g.drawString("Leaderboard: ", 10, 180);
	int y = 220;
	for (int i = 0; i < topPlayerScores.size(); i++) {
	    g.drawString((i+1) + ". " + topPlayerScores.get(i), 10, y);
	    y += 50;
	}
    }

    /**
     * Handles user input on the Game Over screen.
     * Pressing R will restart the game.
     *
     * @param e The key event to handle
     */
    @Override
    public void handleInput(KeyEvent e) {
	if (e.getKeyCode() == KeyEvent.VK_R) {
	    gameLogic.resetGame();
	}
    }
}