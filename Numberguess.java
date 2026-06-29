import java.util.*;

class Numberguess {

    // Generates a random number between 1 and 100
    public static int getRandomNumber() {
        Random rnd = new Random();
        return rnd.nextInt(100) + 1;
    }

    // Checks thet user's guess and returns a hint
    public static String guessResult(int userguess, int secretNumber) {

        if (secretNumber == userguess)
            return "Right";

        else if (Math.abs(userguess - secretNumber) <= 10)
            return "You're close to the number";

        else
            return "You're far away from the number";
    }

    // Handles the complete gameplay
    public static void playGame() {

        // Generate the secret number
        int secretNumber = getRandomNumber();

        
        int userguess;
        String hint;

        // Scanner object for taking user input
        Scanner sc = new Scanner(System.in);

        // Taking the first guess
        System.out.print("Enter a number between 1 and 100: ");
        userguess = sc.nextInt();

        // Validate the first input
        while (userguess < 1 || userguess > 100) {
            System.out.println("Please enter a number within a range of 1 to 100: ");
            userguess = sc.nextInt();
        }

        // Get the initial hint
        hint = guessResult(userguess, secretNumber);

        // Continue the game until the user guesses correctly
        while (true) {

            if (hint.equals("Right")) {
                System.out.println("You guessed it Right!");
                break;
            } else {
                System.out.println(hint);
            }

            // Ask the user to guess again
            System.out.print("Try to guess the right number again: ");
            userguess = sc.nextInt();

            // Validate every new guess
            while (userguess < 1 || userguess > 100) {
                System.out.println("Please enter a number within a range of 1 to 100: ");
                userguess = sc.nextInt();
            }

            // Generate a new hint
            hint = guessResult(userguess, secretNumber);
        }

        // Close the scanner
        sc.close();
    }

    // Program entry point
    public static void main(String[] args) {
        playGame();
    }
}