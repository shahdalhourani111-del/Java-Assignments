import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int secret = 37;
        int guess;
        do {
            System.out.print("Guess the number: ");
            guess = in.nextInt();
            if (guess > secret) {
                System.out.println("Too high!");
            } else if (guess < secret) {
                System.out.println("Too low!");
            }
        } while (guess != secret);
        System.out.println("Correct! You guessed it.");
    }
}
