package com.snakeladder.service;

import com.snakeladder.game.BoardGame;
import com.snakeladder.game.ClassicMode;
import com.snakeladder.game.FastMode;
import com.snakeladder.model.Game;
import com.snakeladder.model.Player;
import com.snakeladder.repository.GameRepository;
import com.snakeladder.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class GameService {
    
    @Autowired
    private GameRepository gameRepository;
    
    @Autowired
    private PlayerRepository playerRepository;
    
    public Game createGame(String gameMode, List<String> playerNames) {
        Game game = new Game(gameMode);
        game = gameRepository.save(game);
        
        for (String playerName : playerNames) {
            Player player = new Player(playerName, game.getId());
            playerRepository.save(player);
        }
        
        return game;
    }
    
    public Map<String, Object> rollDice(Long gameId) {
        Game game = gameRepository.findById(gameId).orElseThrow();
        List<Player> players = playerRepository.findByGameId(gameId);
        
        BoardGame boardGame = createBoardGame(game.getGameMode());
        int diceRoll = boardGame.rollDice();
        
        Player currentPlayer = players.get(game.getCurrentPlayerIndex());
        int newPosition = boardGame.updatePosition(currentPlayer.getPosition(), diceRoll);
        
        currentPlayer.setPosition(newPosition);
        playerRepository.save(currentPlayer);
        
        if (newPosition >= 100) {
            game.setGameFinished(true);
            game.setWinner(currentPlayer.getName());
        } else {
            game.setCurrentPlayerIndex((game.getCurrentPlayerIndex() + 1) % players.size());
        }
        
        gameRepository.save(game);
        
        return Map.of(
            "diceRoll", diceRoll,
            "player", currentPlayer.getName(),
            "newPosition", newPosition,
            "gameFinished", game.isGameFinished(),
            "winner", game.getWinner()
        );
    }
    
    public Game getGame(Long gameId) {
        return gameRepository.findById(gameId).orElseThrow();
    }
    
    public List<Player> getPlayers(Long gameId) {
        return playerRepository.findByGameId(gameId);
    }
    
    public Map<String, Object> getBoardConfig(String gameMode) {
        BoardGame boardGame = createBoardGame(gameMode);
        return Map.of(
            "snakes", boardGame.getSnakes(),
            "ladders", boardGame.getLadders()
        );
    }
    
    private BoardGame createBoardGame(String gameMode) {
        return "FAST".equals(gameMode) ? new FastMode() : new ClassicMode();
    }
}