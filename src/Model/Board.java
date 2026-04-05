package Model;

import java.util.Objects;

public class Board {

    private int size;
    private PlayingPiece [][] board;

    public Board(int n) {
        size = n;
        this.board = new PlayingPiece[size][size];
    }

    public PlayingPiece[][] getBoard() {
        return board;
    }

    public void setBoard(PlayingPiece[][] board) {
        this.board = board;
    }

    public boolean checkCell(int row,int col){
        if(row<0||row>= board.length||col<0||col>=board[0].length)return false;
        return board[row][col] == null;
    }

    public void fillCell(int row,int col, Player player){
        board[row][col] = player.getPiece();
    }

    public boolean checkWinner(Player player){
        for(int i = 0;i<size;i++){
            boolean colCheck = true;
            for(int j = 0;j<size;j++){
                if(Objects.isNull(board[i][j]) || !board[i][j].equals(player.getPiece())){
                    colCheck = false;
                    break;
                }
            }
            if (colCheck){
                return  true;
            }
        }

        for(int j = 0;j<size;j++){
            boolean rowCheck = true;
            for(int i = 0;i<size;i++){
                if(Objects.isNull(board[i][j]) ||!board[i][j].equals(player.getPiece())){
                    rowCheck = false;
                    break;
                }
            }
            if (rowCheck){
                return  true;
            }
        }
        boolean diagonalCheck = true;
        for(int i = 0, j= 0;i<size&&j<size;i++,j++){
            if(Objects.isNull(board[i][j]) ||!board[i][j].equals(player.getPiece())){
                diagonalCheck = false;
            }
        }
        if(diagonalCheck)return true;

        boolean antiDiagonalCheck = true;

        for (int i =0,j=size-1;i<size&&j>=0;i++,j--){
            if(Objects.isNull(board[i][j]) ||!board[i][j].equals(player.getPiece())){
                antiDiagonalCheck = false;
            }
        }

        return antiDiagonalCheck;
    }

    public boolean checkTie(){

        for(int i = 0;i< board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if(board[i][j]==null){
                    return false;
                }
            }
        }
        return true;
    }

    public void printboard(){
        for(int i = 0;i<board.length;i++){
            for(int j = 0;j<board[0].length;j++){
                System.out.print(Objects.isNull(board[i][j])?"_ |":board[i][j].getPlayingPiece()+" |");
            }
            System.out.println();
        }
    }
}
