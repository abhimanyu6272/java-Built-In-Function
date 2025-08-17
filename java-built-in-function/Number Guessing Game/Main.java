import java.util.Random;
import java.util.Scanner;

public class Main{
    public static int generateGuess(int low, int high) {
        Random rand = new Random();
        return rand.nextInt(high - low + 1) + low;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int low = 1, high = 100;
        boolean guessedCorrectly = false;

        System.out.println("Think of a number between 1 and 100. I will try to guess it!");
        System.out.println("Provide feedback: 'low', 'high', or 'correct'.");

        while (!guessedCorrectly && low <= high) {
            int guess = generateGuess(low, high);
            System.out.println("My guess: " + guess);
            System.out.print("Is it 'low', 'high', or 'correct'? ");
            String feedback = sc.next().toLowerCase();

            if (feedback.equals("low")) {
                low = guess + 1;
            } else if (feedback.equals("high")) {
                high = guess - 1;
            } else if (feedback.equals("correct")) {
                guessedCorrectly = true;
                System.out.println("Yay! I guessed your number: " + guess);
            } else {
                System.out.println("Invalid input. Please type 'low', 'high', or 'correct'.");
            }
        }

        if (!guessedCorrectly) {
            System.out.println("Hmm... Something went wrong with your hints.");
        }
    }
}
