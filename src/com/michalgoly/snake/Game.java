package com.michalgoly.snake;

import com.michalgoly.snake.builder.GameConfig;
import com.michalgoly.snake.factory.Fruit;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import com.michalgoly.snake.observer.GameListener;

/**
 * This class is responsible for running the game, or indeed making the
 * snake move. 
 * 
 * @author Michal Goly
 */
public class Game implements Runnable {


	private SnakeFrame frame;
	private GameField gameField;
	private Snake snake;
	private final GameConfig config;
    // private final SnakeEffects effects;
    private volatile boolean paused = false;
    private final List<GameListener> listeners = new CopyOnWriteArrayList<>();

    /**
	 * Used by GameFacade for Pause / Resume
	 */
	public void setPaused(boolean paused) {
		this.paused = paused;
	}
	
	/**
	 * Constructs a new runnable Game object which can be used to create
	 * a Thread. 
	 * @param gameField The rectangular area where snake can move
	 * @param snake The snake object
	 * @param frame The frame which will be notified when the game is over
	 * @param config The game configuration that holds the delay between each tick
	 */
	
	public Game(GameField gameField, Snake snake,
            SnakeFrame frame, GameConfig config) {
    this.frame = frame;
    this.snake = snake;
    this.gameField = gameField;
    this.config = config;
//     this.effects = new SnakeEffects(gameField, config.getDelay()
// );

    this.gameField.setSnakeParts(snake.getParts());
	this.gameField.updateFruits(snake, 0);
}
	

	// @Override
    // public void run() {
    //     try {
    //         while (true) {
    //             if (!paused) {
    //                 snake.move();
    //                 // effects.tick();
    //                 notifyTick();

    //                 Fruit eaten = snake.check();
    //                 if (eaten != null) {
    //                     notifyFruitEaten(eaten);
    //                     // gameField.fruitEaten(eaten);
    //                     // effects.fruitEaten(eaten);
    //                 }

    //                 gameField.updateFruits(snake, config.getDelay());

    //                 if (snake.isGameOver()) {
    //                     notifyGameOver();
    //                     Thread.currentThread().interrupt();
    //                 }

    //                 if (!Thread.currentThread().isInterrupted()) {
    //                     gameField.repaint();
    //                 }
    //             }
    //             Thread.sleep(config.getDelay());
    //         }
    //     } catch (InterruptedException ex) {
    //         frame.gameOver();
    //     }
    // }
    @Override
    public void run() {
        try {
            while (true) {
                if (!paused) {
                    snake.move();
                    notifyTick();

                    Fruit eaten = snake.check();
                    if (eaten != null) {
                        notifyFruitEaten(eaten);
                    }

                    gameField.updateFruits(snake, config.getDelay());

                    if (snake.isGameOver()) {
                        notifyGameOver();
                        break;
                    }

                    gameField.repaint();
                }
                Thread.sleep(config.getDelay());
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    public void addGameListener(GameListener listener) {
    if (listener != null && !listeners.contains(listener)) {
        listeners.add(listener);
    }
    }

    public void removeGameListener(GameListener listener) {
    listeners.remove(listener);
    }

    private void notifyTick() {
    for (GameListener listener : listeners) {
        listener.onTick();
    }
    }      

    private void notifyFruitEaten(Fruit fruit) {
    for (GameListener listener : listeners) {
        listener.onFruitEaten(fruit);
    }
    }

    private void notifyGameOver() {
    for (GameListener listener : listeners) {
        listener.onGameOver();
    }
    }
}
