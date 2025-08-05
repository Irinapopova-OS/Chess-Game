package Chess;

import Main.GamePanel;

import java.io.IOException;

public class Knight extends Piece {
    public Knight(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.KNIGHT;

        if(color == GamePanel.WHITE){
            image = getImage("/pieces/pieces/Chess_nlt60.png");

        }else{
            image = getImage("/pieces/pieces/Chess_ndt60.png");
        }
    }
    public boolean canMove(int targetCol,int targetRow){
        if(isWithinBoard(targetCol,targetRow)){
            if(Math.abs(targetCol-preCol)*Math.abs(targetRow-preRow)==2){
                if(isValidSquare(targetCol,targetRow)){
                    return true;
                }
            }

        }
        return false;
    }
}
