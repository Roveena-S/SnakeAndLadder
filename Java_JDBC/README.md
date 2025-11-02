# Snake & Ladder Game - Spring Boot Project

## Project Overview
A complete Snake & Ladder game implementation demonstrating all OOP concepts:
- **Encapsulation**: Player positions and board configuration stored privately
- **Abstraction**: Abstract BoardGame class with rollDice(), updatePosition()
- **Inheritance**: ClassicMode and FastMode classes
- **Polymorphism**: Override updatePosition() for different configurations

## Setup Instructions for Spring Tool Suite (STS)

### 1. Database Setup (PostgreSQL + pgAdmin)
1. Install PostgreSQL and pgAdmin
2. Create database: `snakeladder`
3. Update `application.properties` with your database credentials

### 2. Import Project in STS
1. Open Spring Tool Suite
2. File → Import → Existing Maven Projects
3. Browse to project folder: `d:\Java_JDBC`
4. Import the project

### 3. Run the Application
1. Right-click on `SnakeLadderApplication.java`
2. Run As → Spring Boot App
3. Access the game at: `http://localhost:8080`

## Project Structure
```
src/main/java/com/snakeladder/
├── SnakeLadderApplication.java     # Main Spring Boot class
├── model/
│   ├── Player.java                 # Player entity (Encapsulation)
│   └── Game.java                   # Game entity
├── game/
│   ├── BoardGame.java              # Abstract class (Abstraction)
│   ├── ClassicMode.java            # Inheritance + Polymorphism
│   └── FastMode.java               # Inheritance + Polymorphism
├── service/
│   └── GameService.java            # Business logic
├── repository/
│   ├── GameRepository.java         # JPA repository
│   └── PlayerRepository.java       # JPA repository
└── controller/
    ├── GameController.java         # REST API endpoints
    └── WebController.java          # Web page controller

src/main/resources/
├── application.properties          # Database configuration
├── templates/
│   └── index.html                  # Main game page
└── static/
    ├── style.css                   # Game styling
    └── script.js                   # Frontend logic
```

## OOP Concepts Implementation

### 1. Encapsulation
- `Player` class: Private fields with public getters/setters
- `Game` class: Private game state with controlled access

### 2. Abstraction
- `BoardGame` abstract class with abstract `updatePosition()` method
- Common `rollDice()` implementation

### 3. Inheritance
- `ClassicMode` extends `BoardGame`
- `FastMode` extends `BoardGame`

### 4. Polymorphism
- Different `updatePosition()` implementations in each mode
- Runtime method resolution based on game mode

## API Endpoints
- `POST /api/game/create` - Create new game
- `POST /api/game/{id}/roll` - Roll dice
- `GET /api/game/{id}` - Get game state
- `GET /api/game/{id}/players` - Get players
- `GET /api/game/board/{mode}` - Get board configuration

## Database Tables
- `games` - Game state and configuration
- `players` - Player information and positions

## Features
- Multiple players (2-4)
- Two game modes (Classic/Fast)
- Real-time position tracking
- Snake and ladder animations
- Persistent game state in PostgreSQL
- Responsive web interface

## Running the Project
1. Ensure PostgreSQL is running
2. Run the Spring Boot application
3. Open browser to `http://localhost:8080`
4. Create game, add players, and start playing!