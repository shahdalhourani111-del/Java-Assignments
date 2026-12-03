import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int mark;
        do {
            System.out.print("Enter a mark (0-100): ");
            mark = in.nextInt();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark!");
            }
        } while (mark < 0 || mark > 100);
        System.out.println("Valid mark: " + mark);
    }
}
