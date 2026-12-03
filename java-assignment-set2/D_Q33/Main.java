public class Main {
    public static void main(String[] args) {
        int[] nums = {20, 55, 70, 49, 90, 51};
        int count = 0;
        for (int n : nums) {
            if (n > 50) {
                count++;
            }
        }
        System.out.println("Values greater than 50: " + count);
    }
}
