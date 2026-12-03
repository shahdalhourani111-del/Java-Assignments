import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a positive integer: ");
        int n = in.nextInt();
        int original = n;
        int digits = 0;
        if (n == 0) {
            digits = 1;
        }
        while (n > 0) {
            n /= 10;
            digits++;
        }
        System.out.println(original + " has " + digits + " digits");
    }
}
