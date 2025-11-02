package com.snakeladder.game;

import java.util.HashMap;

public class FastMode extends BoardGame {
    
    @Override
    protected void initializeBoard() {
        snakes = new HashMap<>();
        ladders = new HashMap<>();
        
        // Fast mode - fewer snakes, more ladders
        snakes.put(32, 10);
        snakes.put(62, 18);
        snakes.put(88, 24);
        snakes.put(95, 56);
        snakes.put(97, 76);
        
        // More ladders for faster gameplay
        ladders.put(2, 37);
        ladders.put(7, 14);
        ladders.put(8, 31);
        ladders.put(15, 26);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(78, 98);
        ladders.put(87, 94);
    }
    
    @Override
    public int updatePosition(int currentPosition, int diceRoll) {
        int newPosition = currentPosition + diceRoll;
        
        // Fast mode allows exact landing on 100
        if (newPosition > BOARD_SIZE) {
            newPosition = BOARD_SIZE - (newPosition - BOARD_SIZE);
        }
        
        return applySnakesAndLadders(newPosition);
    }
}