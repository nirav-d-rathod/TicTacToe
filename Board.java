import java.util.Arrays;

public class Board {
    private final Piece[][] board;
    private final int size;

    public Board(int size) {
        this.size = size;
        board = new Piece[size][size];
        initializeBoard();
    }

    public boolean putPiece(int row, int col, Piece piece) {
        if (isValidPosition(row, col) && board[row][col] == Piece.EMPTY) {
            board[row][col] = piece;
            return true;
        }
        return false;
    }

    public Piece getPiece(int row, int col) {
        if (isValidPosition(row, col)) {
            return board[row][col];
        }
        return null;
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == Piece.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    public int getSize() {
        return size;
    }

    public void printBoard() {
        
        System.out.println();

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    private void initializeBoard() {
       for(Piece[] row : board) {
           Arrays.fill(row, Piece.EMPTY);
       }
    }
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }
}
