
import java.util.Scanner;

public class TicTacToe {
    private static Player player1;
    private static Player player2;
    private static Board board;

    public static void main(String[] args) {
        try(Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("Welcome to Tic Tac Toe!");
                System.out.println("1. Start New Game");
                System.out.println("2. Exit");
                System.out.print("Choose an option: ");
                int choice = scanner.nextInt();
                
                
                switch (choice) {
                    case 1 -> startNewGame(scanner);
                    case 2 -> {
                        System.out.println("Exiting the game. Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }
    }

    private static void startNewGame(Scanner scanner) {
        initUsers(scanner);
        board = new Board(3);
        new GameEngine(board, player1, player2).startGame();
    }

    private static void initUsers(Scanner scanner) {
        System.out.println("Enter name for Player 1 (X): ");
        String player1Name = scanner.nextLine();
        player1 = new Player(player1Name, Piece.X);

        System.out.println("Enter name for Player 2 (O): ");
        String player2Name = scanner.nextLine();
        player2 = new Player(player2Name, Piece.O);
    }
}
