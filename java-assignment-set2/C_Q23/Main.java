import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter password: ");
        String pass = in.nextLine();
        while (!pass.equals("Java123")) {
            System.out.print("Wrong password. Try again: ");
            pass = in.nextLine();
        }
        System.out.println("Access granted!");
    }
}
