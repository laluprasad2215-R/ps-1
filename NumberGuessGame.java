import java.util.Random;
import java.util.Scanner;

public class NumberGuessGame {

    private int secretNumber;

    public NumberGuessGame() {
        Random random = new Random();
        secretNumber = random.nextInt(100) + 1; // 1 to 100
    }

    // Constructor for testing
    public NumberGuessGame(int secretNumber) {
        this.secretNumber = secretNumber;
    }

    public String checkGuess(int guess) {
        if (guess < secretNumber) {
            return "Too Low";
        } else if (guess > secretNumber) {
            return "Too High";
        } else {
            return "Correct";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberGuessGame game = new NumberGuessGame();

        System.out.println("Guess a number between 1 and 100");

        while (true) {
            System.out.print("Enter your guess: ");
            int guess = scanner.nextInt();

            String result = game.checkGuess(guess);
            System.out.println(result);

            if (result.equals("Correct")) {
                System.out.println("You won!");
                break;
            }
        }

        scanner.close();
    }
}