public class Main {
    public static void main(String[] args) {
        Product[] products = {
            new Product("Laptop", 800.0),
            new Product("Mouse", 15.5),
            new Product("Keyboard", 30.0)
        };
        for (Product p : products) {
            System.out.println(p.name + " - $" + p.price);
        }
    }
}
