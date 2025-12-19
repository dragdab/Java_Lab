import java.util.Scanner;
public class hcf {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       // Taking input from the user
       System.out.println("Enter the first number:");
       int num1 = scanner.nextInt();
       System.out.println("Enter the second number:");
       int num2 = scanner.nextInt();
       // Calculate HCF using Euclidean Algorithm
       int hcf = findHCF(num1, num2);
       // Display the result
       System.out.println("HCF of " + num1 + " and " + num2 + " is: " + hcf);
   }
   // Method to calculate HCF using recursion
   private static int findHCF(int a, int b) {
       if (b == 0) {
           return a;
       }
       return findHCF(b, a % b);
   }
}