package se.liu.flappybird.game;


import java.io.*;
import java.util.*;
/**
 * Handles reading from and writing to the leaderboard file for the Flappy Bird game.
 * Maintains a list of player scores stored in a text file and provides
 * functionality to display the top results and save new ones.
 */
public class Leaderboard
{
    private final String filePath;
    /**
     * Creates a new Leaderboard handler for a given file path.
     *
     * @param filePath The path to the leaderboard text file
     */
    public Leaderboard(String filePath){
	this.filePath = filePath;
    }

    /**
     * Retrieves and returns the top player scores from the leaderboard file.
     * The scores are sorted in descending order by score.
     *
     * @param limit The maximum number of top scores to return
     * @return A list of leaderboard entries in the format "username:score"
     */
    public List<String> getLeaderboardScores(int limit) {
	List<String> lines = new ArrayList<>();

	try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
	    String line;
	    while((line = reader.readLine()) != null){
		lines.add(line);
	    }
	}
	catch (IOException e) {
	    e.printStackTrace();
	}


	lines.sort((a, b) -> {
	    double scoreA = Double.parseDouble(a.split(":")[1]);
	    double scoreB = Double.parseDouble(b.split(":")[1]);

	    return Double.compare(scoreB, scoreA);
	});


	return lines.subList(0, Math.min(limit, lines.size()));
    }

    /**
     * Saves the given player's username and score to the leaderboard file.
     * Each entry is appended as a new line in the format "username:score".
     *
     * @param username    The player's username
     * @param playerScore The player's score
     */
    public void savePlayerScore(String username, double playerScore){
	try (FileWriter fw = new FileWriter(filePath, true)){
	    fw.write(username + ":" + (int)playerScore + "\n");
	    System.out.println("score");
	}
	catch(IOException e){
	    e.printStackTrace();
	}
    }
}
