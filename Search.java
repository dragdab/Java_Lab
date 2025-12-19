import java.util.Scanner;

public class Search {

    // Method to check if a number exists in the array
    public static boolean contains(int[] arr, int target) {
        if (arr == null || arr.length == 0) {
            return false; // Empty or null array
        }
        for (int num : arr) {
            if (num == target) {
                return true; // Found the number
            }
        }
        return false; // Not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Get array size
            System.out.print("Enter the number of elements in the array: ");
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
                return;
            }

            int[] arr = new int[n];

            // Get array elements
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Get target number
            System.out.print("Enter the number to search for: ");
            int target = sc.nextInt();

            // Check and display result
            if (contains(arr, target)) {
                System.out.println(target + " exists in the array.");
            } else {
                System.out.println(target + " does not exist in the array.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}


