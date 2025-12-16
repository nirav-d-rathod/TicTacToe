
import java.util.Scanner;

public class GameEngine {
    private final Board board;
    private final Player player1;
    private final Player player2;

    public GameEngine(Board board, Player player1, Player player2) {
        this.board = board;
        this.player1 = player1;
        this.player2 = player2;
    }

    public void startGame() {
        boolean player1Turn = true;
        Player currPlayer = player1;

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) { 
                board.printBoard();

                while(true) { 
                    System.out.println(currPlayer.getName() + "'s turn. Enter row and column: ");
                    int row = scanner.nextInt();
                    int col = scanner.nextInt();
                    if (board.putPiece(row, col, currPlayer.getPiece())) {
                        break;
                    } else {
                        System.out.println("Invalid move. Try again.");
                    }
                }

                board.printBoard();

                if (checkWin(currPlayer.getPiece())) {
                    
                    System.out.println(currPlayer.getName() + " wins!");
                    return;
                }

                if(checkDraw()) {
                    System.out.println("It's a draw!");
                    return;
                }

                player1Turn = !player1Turn;
                currPlayer = player1Turn ? player1 : player2;
            }
        }
    }

    private boolean checkWin(Piece piece) {
        return checkHorizontalWin(piece) || checkVerticalWin(piece) || checkDiagonalWin(piece);
    }

    private boolean checkDraw() {
        return board.isFull();
    }

    private boolean checkHorizontalWin(Piece piece) {
        for (int row = 0; row < board.getSize(); row++) {
            boolean win = true;
            for (int col = 0; col < board.getSize(); col++) {
                if (board.getPiece(row, col) != piece) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private boolean checkVerticalWin(Piece piece) {
        for (int col = 0; col < board.getSize(); col++) {
            boolean win = true;
            for (int row = 0; row < board.getSize(); row++) {
                if (board.getPiece(row, col) != piece) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private boolean checkDiagonalWin(Piece piece) {
        boolean win = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getPiece(i, i) != piece) {
                win = false;
                break;
            }
        }
        if (win) return true;

        win = true;
        for (int i = 0; i < board.getSize(); i++) {
            if (board.getPiece(i, board.getSize() - 1 - i) != piece) {
                win = false;
                break;
            }
        }
        return win;
    }
}
