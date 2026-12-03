import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double total = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark " + i + ": ");
            total += in.nextDouble();
        }
        double average = total / 5;
        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
    }
}
