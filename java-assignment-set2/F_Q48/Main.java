public class Main {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setSalary(3000);
        System.out.println("Salary: " + e.getSalary());

        e.setSalary(-100); // rejected
        System.out.println("Salary: " + e.getSalary());
    }
}
