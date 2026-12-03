public class Main {
    public static void main(String[] args) {
        int[] marks = {45, 67, 50, 89, 32};
        int total = 0;
        for (int m : marks) {
            total += m;
            System.out.println(m + " -> " + (m >= 50 ? "Pass" : "Fail"));
        }
        double average = (double) total / marks.length;
        System.out.println("Average = " + average);
    }
}
