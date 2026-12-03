public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Ahmed");
        s.setAge(20);
        System.out.println(s.getName() + ", " + s.getAge());

        s.setAge(-5); // rejected
        System.out.println("Age still: " + s.getAge());
    }
}
