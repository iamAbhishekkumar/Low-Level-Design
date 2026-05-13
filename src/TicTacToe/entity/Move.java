package TicTacToe.entity;

public class Move {
    private int row;
    private int col;
    private Player player;

    public Move(Player player, int col, int row) {
        this.player = player;
        this.col = col;
        this.row = row;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public Player getPlayer() {
        return player;
    }

}
