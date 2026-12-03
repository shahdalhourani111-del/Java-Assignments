public class Student {
    private String name;
    private int age;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0) {
            System.out.println("Invalid age! Must be 0 or more.");
        } else {
            this.age = age;
        }
    }
}
