package com.snakeladder.game;

import java.util.Map;
import java.util.Random;

public abstract class BoardGame {
    protected static final int BOARD_SIZE = 100;
    protected Map<Integer, Integer> snakes;
    protected Map<Integer, Integer> ladders;
    private Random random = new Random();
    
    public BoardGame() {
        initializeBoard();
    }
    
    protected abstract void initializeBoard();
    
    public int rollDice() {
        return random.nextInt(6) + 1;
    }
    
    public abstract int updatePosition(int currentPosition, int diceRoll);
    
    protected int applySnakesAndLadders(int position) {
        if (snakes.containsKey(position)) {
            return snakes.get(position);
        }
        if (ladders.containsKey(position)) {
            return ladders.get(position);
        }
        return position;
    }
    
    public Map<Integer, Integer> getSnakes() { return snakes; }
    public Map<Integer, Integer> getLadders() { return ladders; }
}