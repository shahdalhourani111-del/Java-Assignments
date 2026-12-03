public class Main {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Ahmed";
        s.age = 20;
        System.out.println("Name: " + s.name + ", Age: " + s.age);
        s.age = -5; // allowed because attributes are public: no protection
        System.out.println("Age: " + s.age);
    }
}
