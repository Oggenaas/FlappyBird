package se.liu.flappybird.game;

import se.liu.flappybird.gameobjects.Bird;
import se.liu.flappybird.gameobjects.EntityManager;
import se.liu.flappybird.gameobjects.Pipe;
import se.liu.flappybird.states.GameOverState;
import se.liu.flappybird.states.GameState;
import se.liu.flappybird.states.PlayingState;
import se.liu.flappybird.states.StartScreenState;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

/**
 * Gamelogic is the main game panel handling rendering, input and game logic
 */
public class GameLogic extends JPanel implements ActionListener, KeyListener {
    private static final int BORDER_WIDTH = 480;
    private static final int BORDER_HEIGHT = 800;

    private String username = "Player";
    private int pipeOpening = BORDER_HEIGHT / 4;


    private double birdXpos = BORDER_WIDTH / 8.0;
    private double birdYpos = BORDER_HEIGHT / 2.0;
    private static final int BIRD_WIDTH = 65;
    private static final int BIRD_HEIGHT = 55;
    private static final int PIPE_X = BORDER_WIDTH;
    private static final int PIPE_Y = 0;
    private static final int PIPE_WIDTH = 80;
    private static final int PIPE_HEIGHT = 600;
    private static final int DIFFICULTY_INCREASER_1 = 10;
    private static final int DIFFICULTY_INCREASER_2 = 5;
    private static final int PIPE_OPENING_DIVISOR = 4;
    private static final int GROUND_LEVEL = 650;


    private Bird bird;
    private EntityManager entityManager;
    private Timer gameLoopTimer;
    private Timer pipeTimer;
    private Leaderboard leaderboard;
    private GameDrawer gameDrawer;


    private GameState currentState;
    private StartScreenState startScreenState;
    private PlayingState playingState;
    private GameOverState gameOverState;

    /**
     * Constructor with username
     *
     * @param username username
     */
    public GameLogic(String username) {
        // Sätt användarnamnet innan tillstånden skapas
        if (username != null && !username.trim().isEmpty()) {
            this.username = username;
        }

        initializeComponents();


        createGameStates();
    }

    /**
     * intitialize the components and calls initTimers to start timers
     */
    private void initializeComponents() {
        leaderboard = new Leaderboard("src/se/liu/flappybird/leaderboard.txt");
        gameDrawer = new GameDrawer();
        entityManager = new EntityManager();

        setPreferredSize(new Dimension(BORDER_WIDTH, BORDER_HEIGHT));
        setFocusable(true);
        addKeyListener(this);

        bird = new Bird(gameDrawer.getBirdImage(), (int)birdXpos, (int)birdYpos, BIRD_WIDTH, BIRD_HEIGHT, GROUND_LEVEL);

        initTimers();
    }

    /**
     * Creates gamestates and sets currentstate to startscreenstate
     */
    private void createGameStates() {
        startScreenState = new StartScreenState(this, gameDrawer, username);
        playingState = new PlayingState(this, gameDrawer, entityManager, bird);
        gameOverState = new GameOverState(this, gameDrawer, username, 0, leaderboard);


        currentState = startScreenState;
    }

    /**
     * Initialize game timers
     */
    private void initTimers() {
        initPipeTimer();
        initGameLoopTimer();
    }

    /**
     * initialize timer for pipeplacements
     */
    private void initPipeTimer() {
        pipeTimer = new Timer(3000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Pipe.placePipes(entityManager.getEntities(), gameDrawer.getTopPipe(), gameDrawer.getBottomPipe(),
                                PIPE_X, PIPE_Y, PIPE_WIDTH, PIPE_HEIGHT, pipeOpening);
            }
        });
    }

    /**
     * Initialize the gameloop timer
     */
    private void initGameLoopTimer() {
        gameLoopTimer = new Timer(1000 / 60, this);
    }

    /**
     * Starts the game by setting currentstate to playingstate
     * and starting timers
     */
    public void startGame() {
        currentState = playingState;
        entityManager.clearAll();
        entityManager.addEntity(bird);
        pipeTimer.start();
        gameLoopTimer.start();
        bird.reset((int)birdXpos, (int)birdYpos);
        bird.jump();
    }

    /**
     * Stops the game by stopping timers and setting currentstate to gameover
     *
     * @param finalScore Slutpoängen
     */
    public void gameOver(double finalScore) {
        pipeTimer.stop();
        gameLoopTimer.stop();
        leaderboard.savePlayerScore(username, finalScore);
        gameOverState = new GameOverState(this, gameDrawer, username, finalScore, leaderboard);
        currentState = gameOverState;
    }




    /**
     * Uppdates the difficulty of the game based on playerscore
     *
     * @param playerScore Playerscore
     */
    public void updateDifficulty(double playerScore) {
        if (playerScore > 0 && playerScore < 15 && playerScore % 2 == 0) {
            pipeOpening -= DIFFICULTY_INCREASER_1;
        } else if (playerScore > 15 && playerScore < 25 && playerScore % 2 == 0) {
            pipeOpening -= DIFFICULTY_INCREASER_2;
        }
    }

    /**
     * Resets the game
     */
    public void resetGame() {
        bird.reset((int)birdXpos, (int)birdYpos);
        entityManager.clearAll();
        entityManager.addEntity(bird);
        playingState.resetScore();
        pipeOpening = BORDER_HEIGHT / PIPE_OPENING_DIVISOR;
        currentState = startScreenState;
        repaint();
    }


    /**
     * Drasws the board by calling the current states render method
     *
     * @param g Graphics object
     */
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        currentState.render(g);
    }


    private long lastTime = System.currentTimeMillis();
    /**
     * Uppdates gamestate for every tick
     *
     * @param e ActionEvent from timer
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        long currentTime = System.currentTimeMillis();
        double deltaTime = (currentTime - lastTime) / 1000.0;
        lastTime = currentTime;

        if (deltaTime > 0.05) deltaTime = 0.05;

        currentState.update(deltaTime);
        repaint();
    }

    /**
     * Handels keypresses and sends to currentstate
     *
     * @param e KeyEvent from keypress
     */
    @Override
    public void keyPressed(KeyEvent e) {
        currentState.handleInput(e);
    }

    /**
     * Unused
     *
     * @param e the event to be processed
     */
    @Override
    public void keyReleased(KeyEvent e) {}

    /**
     * Unused
     *
     * @param e the event to be processed
     */
    @Override
    public void keyTyped(KeyEvent e) {}

    /**
     * Gets width.
     *
     * @return Width
     */
    public int getWidth() {
        return BORDER_WIDTH;
    }

    /**
     * gets Height.
     *
     * @return Height
     */
    public int getHeight() {
        return BORDER_HEIGHT;
    }

    /**
     * Gets bird object.
     *
     * @return Bird object
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets username
     *
     * @return Username
     * */
    public String getUsername() {
        return username;
    }

    /**
     * Get entity handler.
     *
     * @return entity handler
     */
    public EntityManager getEntityManager() {
        return entityManager;
    }
}