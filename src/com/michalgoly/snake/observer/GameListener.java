package com.michalgoly.snake.observer;

import com.michalgoly.snake.factory.Fruit;

/**
 * [Observer - Observer]
 * Defines the events published by Game to registered observers.
 */
public interface GameListener {

    default void onTick() {
    }

    default void onFruitEaten(Fruit fruit) {
    }

    default void onGameOver() {
    }
}
