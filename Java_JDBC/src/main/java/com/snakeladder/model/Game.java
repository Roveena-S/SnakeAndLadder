package com.snakeladder.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String gameMode;
    private int currentPlayerIndex;
    private boolean gameFinished;
    private String winner;
    
    @OneToMany(mappedBy = "gameId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Player> players;
    
    public Game() {}
    
    public Game(String gameMode) {
        this.gameMode = gameMode;
        this.currentPlayerIndex = 0;
        this.gameFinished = false;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getGameMode() { return gameMode; }
    public void setGameMode(String gameMode) { this.gameMode = gameMode; }
    
    public int getCurrentPlayerIndex() { return currentPlayerIndex; }
    public void setCurrentPlayerIndex(int currentPlayerIndex) { this.currentPlayerIndex = currentPlayerIndex; }
    
    public boolean isGameFinished() { return gameFinished; }
    public void setGameFinished(boolean gameFinished) { this.gameFinished = gameFinished; }
    
    public String getWinner() { return winner; }
    public void setWinner(String winner) { this.winner = winner; }
    
    public List<Player> getPlayers() { return players; }
    public void setPlayers(List<Player> players) { this.players = players; }
}