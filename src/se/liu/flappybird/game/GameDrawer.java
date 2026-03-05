package se.liu.flappybird.game;

import se.liu.flappybird.gameobjects.Bird;
import se.liu.flappybird.gameobjects.Pipe;

import javax.swing.*;
import java.awt.*;
import java.util.List;
/**
 * GameDrawer handles all rendering operations for the Flappy Bird game.
 * This class is responsible for loading game images and drawing all game elements
 * such as the background, bird, pipes, score, and game over screen.
 */
public class GameDrawer
{
    // Images
    private final Image background;
    private final Image birdImage;
    private final Image topPipe;
    private final Image bottomPipe;

    /**
     * Constructor for the GameDrawer class.
     * Loads all necessary game images from resources.
     */
    public GameDrawer() {
	background = new ImageIcon(ClassLoader.getSystemResource("images/background2.png")).getImage();
	birdImage = new ImageIcon(ClassLoader.getSystemResource("images/bird2.png")).getImage();
	topPipe = new ImageIcon(ClassLoader.getSystemResource("images/toppipe.png")).getImage();
	bottomPipe = new ImageIcon(ClassLoader.getSystemResource("images/bottompipe.png")).getImage();
    }

    /**
     * Draws player score on screen
     *
     * @param g Graphics object to draw on
     * @param playerScore current score
     */
    public void drawScore(Graphics g, double playerScore) {
	g.setColor(Color.WHITE);
	g.setFont(new Font("Times New Roman", Font.BOLD, 32));
	g.drawString(String.valueOf((int) playerScore), 10, 35);
    }

    /**
     * Returns the background image.
     *
     * @return The background image
     */
    public Image getBackground() {
	return background;
    }

    /**
     * Returns the bird image.
     *
     * @return The bird image
     */
    public Image getBirdImage() {
	return birdImage;
    }

    /**
     * Returns the top pipe image.
     *
     * @return The top pipe image
     */
    public Image getTopPipe() {
	return topPipe;
    }

    /**
     * Returns the bottom pipe image.
     *
     * @return The bottom pipe image
     */
    public Image getBottomPipe() {
	return bottomPipe;
    }
}