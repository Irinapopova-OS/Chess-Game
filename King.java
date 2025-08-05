package Chess;

import Main.GamePanel;

import java.io.IOException;

public class King extends Piece {
    public King(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.KING;

        if (color == GamePanel.WHITE) {
            image = getImage("/pieces/pieces/Chess_klt60.png");

        } else {
            image = getImage("/pieces/pieces/Chess_kdt60.png");
        }
    }

    public boolean canMove(int targetCol, int targetRow) {
        if(isWithinBoard(targetCol,targetRow)){
            if(Math.abs(targetCol-preCol)+Math.abs(targetRow-preRow)==1 ||
                    Math.abs(targetCol-preCol)*Math.abs(targetRow-preRow)==1){
                if(isValidSquare(targetCol,targetRow)){
                    return true;
                }
            }
            if(moved == false){

                //Right castling
                if(targetCol == preCol+2 && targetRow==preRow&&pieceIsOnStraightLine(targetCol,targetRow)==false){
                    for(Piece piece:GamePanel.simPieces){
                        if(piece.col == preCol+3 && piece.row == preRow && piece.moved==false){
                            return true;
                        }
                    }
                }
                //Left castling
                if(targetCol == preCol-2 && targetRow==preRow&&pieceIsOnStraightLine(targetCol,targetRow)==false){
                    Piece p[] = new Piece[2];
                    for(Piece piece: GamePanel.simPieces){
                        if(piece.col==preCol-3 && piece.row == targetRow){
                            p[0] = piece;
                        }
                        if(piece.col==preCol-4 && piece.row==preRow){
                            p[1] = piece;
                        }
                        if(p[0]==null&&p[1]!=null&&p[1].moved==false){
                            GamePanel.castlingP = p[1];
                            return true;
                        }
                    }
                }


            }
        }

        return false;
    }
}
