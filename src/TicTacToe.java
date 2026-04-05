import Enums.PieceType;
import Model.Board;
import Model.Player;
import Model.PlayingPieceO;
import Model.PlayingPieceX;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Scanner;

public class TicTacToe {
    Deque<Player> players;
    Board board;

    public TicTacToe(String player1, String player2) {
        this.players = new ArrayDeque<>(Arrays.asList(new Player(player1, new PlayingPieceO()), new Player(player2,new PlayingPieceX())));
        this.board = new Board(3);
    }

    public void play(){

        while(true){
            Scanner scanner = new Scanner(System.in);
            Player currPlayer = players.peek();
            System.out.println(currPlayer.getName()+" Please cell row and col");
            System.out.println("Enter row of cell");
            int row = scanner.nextInt();
            System.out.println("Enter col of the cell");
            int col = scanner.nextInt();
            if(!board.checkCell(row,col)){
                System.out.println("Invalid row or col");
                continue;
            }
            board.fillCell(row,col, currPlayer);

            board.printboard();

            if(board.checkWinner(currPlayer)){
                System.out.println(currPlayer.getName()+" is Winner");
                break;
            }

            if(board.checkTie()){
                System.out.println("Game is Tie");
                break;
            }

            players.poll();

            players.add(currPlayer);
        }
    }

}
