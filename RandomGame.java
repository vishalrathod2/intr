import java.util.Random;
import java.util.Scanner;

public class RandomGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int rndNumber = random.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;
        int maxAttempts = 10;

        System.out.println("Welcome To The Number Guessing Game");
        System.out.println("Guess the number between 1 and 100");
        System.out.println("You Have Only " + maxAttempts + " Attempts.\n");

        while (attempts < maxAttempts) {
            System.out.print("Enter your guessing number: ");

            // Handle invalid (non-integer) input
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // clear invalid input
                continue;
            }

            guess = sc.nextInt();
            attempts++;

            // Handle out-of-range input
            if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
                continue;
            }

            if (guess < rndNumber) {
                System.out.println("This number is too low.");
            } else if (guess > rndNumber) {
                System.out.println("This number is too high.");
            } else {
                System.out.println("Congratulations You guessed the correct number in "
                        + attempts + " attempts.");
                break;
            }

            System.out.println("Attempts left: " + (maxAttempts - attempts));
            System.out.println();
        }

        if (guess != rndNumber) {
            System.out.println("Game Over The Correct Number Is: " + rndNumber);
        }

        sc.close();
    }
}
