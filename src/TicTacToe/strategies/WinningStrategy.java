package TicTacToe.strategies;

import TicTacToe.entity.Board;
import TicTacToe.entity.Move;

public interface WinningStrategy {
    boolean checkWin(Board board, Move move);
}
