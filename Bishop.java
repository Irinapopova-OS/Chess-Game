package Chess;

import Main.GamePanel;

import java.io.IOException;

public class Bishop extends Piece {
    public Bishop(int color, int col, int row) throws IOException {
        super(color, col, row);

        type = Type.BISHOP;

        if (color == GamePanel.WHITE) {
            image = getImage("/pieces/pieces/Chess_blt60.png");

        } else {
            image = getImage("/pieces/pieces/Chess_bdt60.png");
        }
    }

    public boolean canMove(int targetCol, int targetRow) {
        if (isWithinBoard(targetCol, targetRow) && isSameSquare(targetCol, targetRow) == false) {
            if (Math.abs(targetCol - preCol) == Math.abs(targetRow - preRow)) {
                if (isValidSquare(targetCol, targetRow) && pieceIsOnDiagonalLine(targetCol, targetRow) == false) {
                    return true;
                }
            }
        }
        return false;
    }
}