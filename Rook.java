package Chess;
import Main.GamePanel;

import java.io.IOException;

public class Rook extends Piece {
    public Rook(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.ROOK;

        if(color == GamePanel.WHITE){
            image = getImage("/pieces/pieces/Chess_rlt60.png");
        }
        else{
            image = getImage("/pieces/pieces/Chess_rdt60.png");
        }
    }
    public boolean canMove(int targetCol, int targetRow){
        if(isWithinBoard(targetCol,targetRow)&&isSameSquare(targetCol,targetRow)==false){
            if(targetCol==preCol || targetRow == preRow){
                if(isValidSquare(targetCol,targetRow)&&pieceIsOnStraightLine(targetCol,targetRow)==false){
                    return true;
                }

            }
        }
        return false;
    }
}
