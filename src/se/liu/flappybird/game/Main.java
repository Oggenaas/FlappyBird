package se.liu.flappybird.game;

import javax.swing.*;
import javax.swing.JOptionPane;

/**
 * The start class where you run the game from
 */
public class Main
    /*
    Corners:
    Top Left: (0,0)
    Top Right: (480,0)
    Bottom Left: (0,800)
    Bottom Right: (480,800)
    */

{
    /**
     * The entry point for the Flappy Bird game.
     * <p>
     * Sets up the main application window (JFrame), configures its size,
     * and adds the FlappyBird game panel to it.
     * Initializes the game to match the background image resolution.
     */
    public static void main(String[] args)
    {
        String username = JOptionPane.showInputDialog( " Welcome to Flappy Bird!, Please enter your username here: ");
        if(username == null){
            System.exit(0);
        } else if (username.trim().isEmpty()) {
            username = "Player";
        }

        int borderWidth = 480;
        int borderHeight = 800;

        JFrame frame = new JFrame("Flappy Bird Game!");

        frame.setSize(borderWidth,borderHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GameLogic flappyBird = new GameLogic(username);
        frame.add(flappyBird);
        frame.pack();
        flappyBird.requestFocus();
        frame.setVisible(true);
    }
}
