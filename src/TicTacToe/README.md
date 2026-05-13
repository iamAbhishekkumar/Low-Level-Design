# Tic Tac Toe
Simple Tic Tac Toe Implementation in Java

## Functional Requirements :
1. 2 players
2. 3×3 board
3. Players take turns
4. Detect win / draw
5. Game ends when win/draw

#### Assumptions
Console-based (no UI)
Single game at a time
No AI for now


## Non Functional Requirements : 
1. The design should follow OOPs with clear responsibilities and separation of concerns.
2. The system should be modular and extensible to support future features like larger boards, AI opponent, move history, etc.
3. The game logic should be testable and easy to maintain.
4. The system should provide clear console output that reflects the current state of the game board.

## Core Entity
- Game
- Board
- Cell
- Player
- Move
- WinningStrategy

## Class Diagram
1. Game
 - board : Board
 - players : Queue<Player>
 - status : GameStatus 
 - start()
 - makeMove(int row, int col)

2. Board
- size : int
- grid : Cell[][]
- isValidMove(row, col)
- applyMove(row, col, Symbol)

3. Cell
- symbol : Symbol

4. Player
- name : String
- symbol : Symbol

5. WinningStrategy (interface)
- checkWin(Board, Move) : boolean

6. Move
 - row : int
 - col : int
 - player : Player