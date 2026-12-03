public class Main {
    public static void main(String[] args) {
        Car c1 = new Car();
        c1.brand = "Toyota";
        c1.model = "Corolla";
        c1.year = 2020;

        Car c2 = new Car();
        c2.brand = "Honda";
        c2.model = "Civic";
        c2.year = 2022;

        c1.displayDetails();
        c2.displayDetails();
    }
}
