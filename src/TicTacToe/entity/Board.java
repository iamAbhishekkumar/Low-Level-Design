package TicTacToe.entity;

import TicTacToe.enums.Symbol;

public class Board {
    private int size;
    private Symbol [][] grid;


    boolean isValidMove(int row, int col){
        return row >= 0 && col >= 0 && row < size && col < size && grid[row][col] == Symbol.EMPTY;
    }

    void applyMove(int row, int col, Symbol symbol){
        grid[row][col] = symbol;
    }

    public Board(int size) {
        this.size = size;
        grid = new Symbol[size][size];
        for(int i = 0;i < size;i++){
            for(int j = 0;j < size;j++){
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public Symbol[][] getGrid() {
        return grid;
    }
}
