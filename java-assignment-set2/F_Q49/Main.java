public class Main {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = new Circle(-3); // rejected

        System.out.println("Area 1 = " + c1.calculateArea());
        System.out.println("Area 2 = " + c2.calculateArea());

        c2.setRadius(2.5);
        System.out.println("Area 2 (after fix) = " + c2.calculateArea());
    }
}
