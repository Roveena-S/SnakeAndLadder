package com.snakeladder.model;

import jakarta.persistence.*;

@Entity
@Table(name = "players")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private int position;
    private Long gameId;
    
    public Player() {}
    
    public Player(String name, Long gameId) {
        this.name = name;
        this.position = 0;
        this.gameId = gameId;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
    
    public Long getGameId() { return gameId; }
    public void setGameId(Long gameId) { this.gameId = gameId; }
}