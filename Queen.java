package Chess;

import Main.GamePanel;

import java.io.IOException;

public class Queen extends Piece {
    public Queen(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.QUEEN;

        if (color == GamePanel.WHITE) {
            image = getImage("/pieces/pieces/Chess_qlt60.png");

        } else {
            image = getImage("/pieces/pieces/Chess_qdt60.png");
        }
    }
    public boolean canMove(int targetCol,int targetRow){
        if(isWithinBoard(targetCol,targetRow)&&isSameSquare(targetCol,targetRow)==false){
            //Vertical & Horizontal
            if(targetCol==preCol || targetRow == preRow){
                if(isValidSquare(targetCol,targetRow)&&pieceIsOnStraightLine(targetCol,targetRow)==false){
                    return true;
                }
            }
            //Diagonal
            if(Math.abs(targetCol-preCol)==Math.abs(targetRow-preRow)){
                if(isValidSquare(targetCol,targetRow)&&pieceIsOnDiagonalLine(targetCol,targetRow)==false){
                    return true;
                }
            }
        }
        return false;
    }
}
