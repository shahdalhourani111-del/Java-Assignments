public class Main {
    public static void main(String[] args) {
        int[] nums = {23, 78, 12, 95, 41};
        int largest = nums[0];
        for (int n : nums) {
            if (n > largest) {
                largest = n;
            }
        }
        System.out.println("Largest = " + largest);
    }
}
