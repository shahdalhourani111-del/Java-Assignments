import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double total = 0;
        double price;
        do {
            System.out.print("Enter item price (-1 to finish): ");
            price = in.nextDouble();
            if (price != -1) {
                total += price;
            }
        } while (price != -1);
        System.out.println("Total price = " + total);
    }
}
