package TicTacToe;

import TicTacToe.entity.Game;
import TicTacToe.entity.Player;
import TicTacToe.enums.Symbol;

public class Main {
    public static void main(String[] args) {
        Player p1 = new Player("John", Symbol.X);
        Player p2 = new Player("Ryan", Symbol.O);
        Game game = new Game();
        game.start(p1,p2);
        game.makeMove(0,0); // X
        game.makeMove(0,1); // O
        game.makeMove(0,2); // X

        game.makeMove(1,1); // O
        game.makeMove(1,0); // X
        game.makeMove(1,2); // O

        game.makeMove(2,1); // X
        game.makeMove(2,0); // O
        game.makeMove(2,2); // X

    }
}
