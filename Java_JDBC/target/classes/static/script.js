let currentGame = null;
let players = [];
let boardConfig = {};

function generatePlayerInputs() {
    const count = document.getElementById('playerCount').value;
    const container = document.getElementById('playerInputs');
    container.innerHTML = '';
    
    for (let i = 1; i <= count; i++) {
        const div = document.createElement('div');
        div.className = 'form-group';
        div.innerHTML = `
            <label>Player ${i} Name:</label>
            <input type="text" id="player${i}" placeholder="Enter player ${i} name" value="Player ${i}">
        `;
        container.appendChild(div);
    }
}

async function startGame() {
    const gameMode = document.getElementById('gameMode').value;
    const playerCount = document.getElementById('playerCount').value;
    const playerNames = [];
    
    for (let i = 1; i <= playerCount; i++) {
        const name = document.getElementById(`player${i}`).value || `Player ${i}`;
        playerNames.push(name);
    }
    
    try {
        const response = await fetch('/api/game/create', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ gameMode, playerNames })
        });
        
        currentGame = await response.json();
        
        const playersResponse = await fetch(`/api/game/${currentGame.id}/players`);
        players = await playersResponse.json();
        
        const boardResponse = await fetch(`/api/game/board/${gameMode}`);
        boardConfig = await boardResponse.json();
        
        document.getElementById('gameSetup').style.display = 'none';
        document.getElementById('gameBoard').style.display = 'block';
        
        createBoard();
        updateGameDisplay();
        
    } catch (error) {
        console.error('Error starting game:', error);
        alert('Error starting game. Please try again.');
    }
}

function createBoard() {
    const board = document.getElementById('board');
    board.innerHTML = '';
    
    for (let i = 100; i >= 1; i--) {
        const cell = document.createElement('div');
        cell.className = 'cell';
        cell.id = `cell-${i}`;
        cell.textContent = i;
        
        if (boardConfig.snakes && boardConfig.snakes[i]) {
            cell.classList.add('snake');
            cell.title = `Snake: ${i} → ${boardConfig.snakes[i]}`;
        }
        
        if (boardConfig.ladders && boardConfig.ladders[i]) {
            cell.classList.add('ladder');
            cell.title = `Ladder: ${i} → ${boardConfig.ladders[i]}`;
        }
        
        board.appendChild(cell);
    }
    
    updatePlayerPositions();
}

function updatePlayerPositions() {
    document.querySelectorAll('.player').forEach(p => p.remove());
    
    players.forEach((player, index) => {
        if (player.position > 0) {
            const cell = document.getElementById(`cell-${player.position}`);
            const playerDiv = document.createElement('div');
            playerDiv.className = `player player${index + 1}`;
            playerDiv.textContent = (index + 1).toString();
            playerDiv.style.top = `${Math.floor(index / 2) * 12}px`;
            playerDiv.style.left = `${(index % 2) * 12}px`;
            cell.appendChild(playerDiv);
        }
    });
}

function updateGameDisplay() {
    const currentPlayerName = players[currentGame.currentPlayerIndex]?.name || 'Unknown';
    document.getElementById('currentPlayer').textContent = `Current Player: ${currentPlayerName}`;
    
    const positionsDiv = document.getElementById('playerPositions');
    positionsDiv.innerHTML = '';
    
    players.forEach((player, index) => {
        const playerInfo = document.createElement('div');
        playerInfo.className = 'player-info';
        playerInfo.innerHTML = `
            <div class="player player${index + 1}" style="position: relative; margin: 0 auto 5px;">${index + 1}</div>
            <div>${player.name}</div>
            <div>Position: ${player.position}</div>
        `;
        positionsDiv.appendChild(playerInfo);
    });
}

async function rollDice() {
    if (!currentGame || currentGame.gameFinished) return;
    
    document.getElementById('rollButton').disabled = true;
    
    try {
        const response = await fetch(`/api/game/${currentGame.id}/roll`, {
            method: 'POST'
        });
        
        const result = await response.json();
        
        document.getElementById('diceResult').innerHTML = `
            <div>🎲 ${result.player} rolled: ${result.diceRoll}</div>
            <div>New position: ${result.newPosition}</div>
        `;
        
        const playersResponse = await fetch(`/api/game/${currentGame.id}/players`);
        players = await playersResponse.json();
        
        const gameResponse = await fetch(`/api/game/${currentGame.id}`);
        currentGame = await gameResponse.json();
        
        updatePlayerPositions();
        updateGameDisplay();
        
        if (result.gameFinished) {
            document.getElementById('winner').textContent = `🎉 ${result.winner} wins! 🎉`;
            document.getElementById('gameBoard').style.display = 'none';
            document.getElementById('gameResult').style.display = 'block';
        }
        
    } catch (error) {
        console.error('Error rolling dice:', error);
        alert('Error rolling dice. Please try again.');
    }
    
    setTimeout(() => {
        document.getElementById('rollButton').disabled = false;
    }, 1000);
}

function resetGame() {
    currentGame = null;
    players = [];
    boardConfig = {};
    
    document.getElementById('gameSetup').style.display = 'block';
    document.getElementById('gameBoard').style.display = 'none';
    document.getElementById('gameResult').style.display = 'none';
    
    document.getElementById('diceResult').innerHTML = '';
    generatePlayerInputs();
}

// Initialize player inputs on page load
generatePlayerInputs();