import java.util.Scanner;

public class TargetSum {

   
    public static int[] findTwoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            return null; // Not enough elements
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return null; // No pair found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] nums = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input. Please enter integers only.");
                    return;
                }
                nums[i] = sc.nextInt();
            }

            // Input target value
            System.out.print("Enter target sum: ");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter an integer.");
                return;
            }
            int target = sc.nextInt();

            // Find and display result
            int[] result = findTwoSum(nums, target);
            if (result != null) {
                System.out.println("Indices: " + result[0] + ", " + result[1]);
                System.out.println("Values: " + nums[result[0]] + ", " + nums[result[1]]);
            } else {
                System.out.println("No two numbers add up to the target.");
            }
        } finally {
            sc.close();
        }
    }
}
