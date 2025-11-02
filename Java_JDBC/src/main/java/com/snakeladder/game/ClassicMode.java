package com.snakeladder.game;

import java.util.HashMap;

public class ClassicMode extends BoardGame {
    
    @Override
    protected void initializeBoard() {
        snakes = new HashMap<>();
        ladders = new HashMap<>();
        
        // Classic snakes configuration
        snakes.put(16, 6);
        snakes.put(47, 26);
        snakes.put(49, 11);
        snakes.put(56, 53);
        snakes.put(62, 19);
        snakes.put(64, 60);
        snakes.put(87, 24);
        snakes.put(93, 73);
        snakes.put(95, 75);
        snakes.put(98, 78);
        
        // Classic ladders configuration
        ladders.put(1, 38);
        ladders.put(4, 14);
        ladders.put(9, 21);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(80, 100);
    }
    
    @Override
    public int updatePosition(int currentPosition, int diceRoll) {
        int newPosition = currentPosition + diceRoll;
        
        if (newPosition > BOARD_SIZE) {
            return currentPosition; // Stay at current position if exceeds board
        }
        
        return applySnakesAndLadders(newPosition);
    }
}