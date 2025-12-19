import java.util.Scanner;
public class SumOfNaturalNumbers {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
       int n;
       int sum = 0;
	System.out.print("Enter value of n");
	n = sc.nextInt();
       // Using a for loop to calculate the sum
       for (int i = 1; i <= n; i++) {
           sum += i;
       }
       System.out.println("Sum of first " + n + " natural numbers = " + sum);
   }
}