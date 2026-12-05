package com.michalgoly.snake.Facade;

import com.michalgoly.snake.builder.GameConfig;
import com.michalgoly.snake.Game;
import com.michalgoly.snake.GameField;
import com.michalgoly.snake.ScorePanel;
import com.michalgoly.snake.Snake;
import com.michalgoly.snake.SnakeFrame;
import com.michalgoly.snake.Direction;
import com.michalgoly.snake.SnakeEffects;

public class GameFacade {

    private final GameField gameField;
    private final ScorePanel scorePanel;
    private final SnakeFrame frame;
    private final GameConfig config;
    // new
    private SnakeEffects effects;

    private Snake snake;
    private Game game;
    private Thread thread;

    public GameFacade(
            GameField gameField,
            ScorePanel scorePanel,
            SnakeFrame frame,
            GameConfig config) {

        this.gameField = gameField;
        this.scorePanel = scorePanel;
        this.frame = frame;
        this.config = config;

        createGame();
    }

    // private void createGame() {
    //     snake = new Snake(gameField, scorePanel);
    //     game = new Game(gameField, snake, frame, config);
    //     thread = new Thread(game);
    // }
    private void createGame() {
    snake = new Snake(gameField);
    game = new Game(gameField, snake, frame, config);
    effects = new SnakeEffects(gameField, config.getDelay());
    thread = new Thread(game);

    game.addGameListener(gameField);
    game.addGameListener(scorePanel);
    game.addGameListener(effects);
    game.addGameListener(frame);

}

   public void startGame() {
    if (thread != null && !thread.isAlive()) {
        thread.start();
    }
}

    public void changeDirection(Direction direction) {
        if (snake != null) {
            snake.changeDirection(direction);
        }
    }

    public void pauseGame() {
        game.setPaused(true);
    }

    public void resumeGame() {
        game.setPaused(false);
    }
    
    public void restartGame() {
        // Reset the game state
        snake = null;
        game = null;
        thread = null;
        effects = null;

        scorePanel.clear();
        gameField.initDefaults();

        // Create a fresh game and thread
        createGame();

        scorePanel.repaint();
        gameField.repaint();
    }
}
