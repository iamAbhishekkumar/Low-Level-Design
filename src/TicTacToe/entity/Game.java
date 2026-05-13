package TicTacToe.entity;

import TicTacToe.enums.GameStatus;
import TicTacToe.strategies.DefaultWinningStrategy;
import TicTacToe.strategies.WinningStrategy;

import java.util.ArrayDeque;
import java.util.Queue;

public class Game {
    private Board board;
    private Queue<Player> players;
    private WinningStrategy strategy;
    private GameStatus gameStatus;
    private int moveCount;
    private int maxMoves;

    public void start(Player p1, Player p2){
        board = new Board(3);
        players = new ArrayDeque<>();
        players.add(p1);
        players.add(p2);

        strategy = new DefaultWinningStrategy();

        gameStatus = GameStatus.IN_PROGRESS;
        moveCount = 0;
        maxMoves = 3 * 3;
    }

    public void makeMove(int row, int col){
        Player current = players.poll();
        ++moveCount;

        if(!board.isValidMove(row, col))
            throw new IllegalArgumentException("Invalid Move");
        if(current == null)
            throw new UnknownError("Player getting as null");

        board.applyMove(row, col, current.getSymbol());
        Move move = new Move(current, row, col);
        if(strategy.checkWin(board, move)) {
            System.out.println("Player " + move.getPlayer().getName() + " won");
            gameStatus = GameStatus.WON;
            System.exit(0);
        }
        else if(moveCount == maxMoves) {
            System.out.println("Game Draws");
            gameStatus = GameStatus.DRAW;
            System.exit(0);
        }
        players.add(current);
    }

}
