package com.snakeladder.controller;

import com.snakeladder.model.Game;
import com.snakeladder.model.Player;
import com.snakeladder.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class GameController {
    
    @Autowired
    private GameService gameService;
    
    @PostMapping("/create")
    public Game createGame(@RequestBody Map<String, Object> request) {
        String gameMode = (String) request.get("gameMode");
        List<String> playerNames = (List<String>) request.get("playerNames");
        return gameService.createGame(gameMode, playerNames);
    }
    
    @PostMapping("/{gameId}/roll")
    public Map<String, Object> rollDice(@PathVariable Long gameId) {
        return gameService.rollDice(gameId);
    }
    
    @GetMapping("/{gameId}")
    public Game getGame(@PathVariable Long gameId) {
        return gameService.getGame(gameId);
    }
    
    @GetMapping("/{gameId}/players")
    public List<Player> getPlayers(@PathVariable Long gameId) {
        return gameService.getPlayers(gameId);
    }
    
    @GetMapping("/board/{gameMode}")
    public Map<String, Object> getBoardConfig(@PathVariable String gameMode) {
        return gameService.getBoardConfig(gameMode);
    }
}