
import java.util.Scanner;

public class PacmanGame {
    public static void main(String[] args) {
        GameBoard board = new GameBoard();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===**PACMAN GAME**===");
        System.out.println("Controls: W(Up), S(Down), A(Left), D(Right)");

        while (true) {
            board.printBoard();
            if (board.isGameOver()) {
                break;
            }

            System.out.print("Enter move (W/A/S/D): ");
            String input = scanner.next().toUpperCase();
            if (!input.isEmpty()) {
                board.movePacman(input.charAt(0));
            }

            board.moveGhosts();
            board.checkCollisions();
        }
        scanner.close();
        System.out.println("Thanks for playing!");
    }
}