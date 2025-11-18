import java.util.Scanner;

public class DistinctDigitLottery {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Generate first digit
        int digit1 = (int)(Math.random() * 10);

        // Generate second digit until it's different
        int digit2;
        do {
            digit2 = (int)(Math.random() * 10);
        } while (digit2 == digit1);

        // Combine digits into a two-digit number
        int lottery = digit1 * 10 + digit2;

        // Prompt user for guess
        System.out.print("Enter your lottery guess (two distinct digits): ");
        int guess = input.nextInt();

        // Extract digits from guess
        int guessDigit1 = guess / 10;
        int guessDigit2 = guess % 10;

        // Display lottery number
        System.out.println("Lottery number: " + lottery);

        // Check for matches
        if (guess == lottery) {
            System.out.println("Exact match: you win $10,000!");
        } else if (guessDigit1 == digit2 && guessDigit2 == digit1) {
            System.out.println("Match all digits: you win $3,000!");
        } else if (guessDigit1 == digit1 || guessDigit1 == digit2 ||
                   guessDigit2 == digit1 || guessDigit2 == digit2) {
            System.out.println("Match one digit: you win $1,000!");
        } else {
            System.out.println("Sorry, no match.");
        }

        input.close();
    }
}