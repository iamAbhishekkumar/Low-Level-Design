package TicTacToe.strategies;

import TicTacToe.entity.Board;
import TicTacToe.entity.Move;
import TicTacToe.enums.Symbol;

public class DefaultWinningStrategy implements WinningStrategy {

    @Override
    public boolean checkWin(Board board, Move move) {
        int r = move.getRow();
        int c = move.getCol();
        Symbol symbol = move.getPlayer().getSymbol();
        Symbol[][] grid = board.getGrid();

        return checkRow(grid,r, symbol) || checkColumn(grid, c, symbol) || checkDiagonal(grid, symbol);
    }

    private boolean checkRow(Symbol[][] grid, int r,Symbol symbol){
        for(int i = 0;i < grid.length ;i++){
            if(grid[r][i] != symbol)
                return false;
        }
        return true;
    }

    private boolean checkColumn(Symbol[][] grid, int c,Symbol symbol){
        for(int i = 0;i < grid.length ;i++){
            if(grid[i][c] != symbol)
                return false;
        }
        return true;
    }

    private  boolean checkDiagonal(Symbol[][] grid, Symbol symbol){
        boolean mainDiagonal = true, antiDiagonal = true;
        for(int i = 0;i < grid.length;i++){
            if(grid[i][i] != symbol){
                mainDiagonal = false;
                break;
            }
        }

        for(int i = 0;i < grid.length;i++){
            if(grid[i][grid.length - 1 - i] != symbol){
                antiDiagonal = false;
                break;
            }
        }
        return mainDiagonal || antiDiagonal;
    }




}
