import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1. Add\n2. Subtract\n3. Multiply\n4. Exit");
            System.out.print("Choose: ");
            choice = in.nextInt();
            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter two numbers: ");
                int a = in.nextInt();
                int b = in.nextInt();
                if (choice == 1) {
                    System.out.println("Result = " + (a + b));
                } else if (choice == 2) {
                    System.out.println("Result = " + (a - b));
                } else {
                    System.out.println("Result = " + (a * b));
                }
            } else if (choice != 4) {
                System.out.println("Invalid option.");
            }
        } while (choice != 4);
        System.out.println("Goodbye!");
    }
}
