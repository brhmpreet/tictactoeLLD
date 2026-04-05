package Model;

import Enums.PieceType;

public class PlayingPiece {
    private PieceType playingPiece;



    public PlayingPiece(PieceType playingPiece){
        this.playingPiece = playingPiece;
    }

    public PieceType getPlayingPiece() {
        return playingPiece;
    }

    public void setPlayingPiece(PieceType playingPiece) {
        this.playingPiece = playingPiece;
    }
}
