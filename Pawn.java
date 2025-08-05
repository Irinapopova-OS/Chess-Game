package Chess;
import Main.GamePanel;

import java.io.IOException;

public class Pawn extends Piece {

    public Pawn(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.PAWN;

        if(color== GamePanel.WHITE){
            image = getImage("/pieces/pieces/Chess_plt60.png");

        }else {
            image = getImage("/pieces/pieces/Chess_pdt60.png");
        }

    }
    public boolean canMove(int targetCol,int targetRow){
        if(isWithinBoard(targetCol,targetRow)&&isSameSquare(targetCol,targetRow)==false) {
            //Define the move value based on color
            int moveValue;
            if (color == GamePanel.WHITE) {
                moveValue = -1;
            } else {
                moveValue = 1;
            }
            //Check the hitting place
            hittingP = getHitting(targetCol, targetRow);
            //Square Movement
            if (targetCol == preCol && targetRow == preRow + moveValue && hittingP == null) {
                return true;
            }
            //aquires movement
            if(targetCol==preCol &&targetRow==preRow+moveValue*2&&hittingP==null&&moved==false&&pieceIsOnStraightLine(targetCol,targetRow)==false){
                return true;
            }
            //Diagonal movement & capturing pieces
            if(Math.abs(targetCol-preCol)==1 && targetRow==preRow+moveValue&&hittingP!=null&&hittingP.color!=color){
                return true;
            }
            //En Passant
            if(Math.abs(targetCol-preCol)==1&&targetRow==preRow+moveValue){
                for(Piece piece: GamePanel.simPieces){
                    if(piece.col == targetCol && piece.row ==preRow && piece.twoStepped==true){
                        hittingP = piece;
                        return true;
                    }
                }
            }


        }
        return false;
    }
}
