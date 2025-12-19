import java.util.Scanner;
public class fibonacci {
   
   public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
       int n1 = 0, n2 = 1; 
       int n3; 
       
	System.out.print("Enter no. of terms of series");

       int count = scanner.nextInt();

       System.out.println("Fibonacci Series up to " + count + " terms:");
      
       System.out.print(n1 + " " + n2);

       for (int i = 2; i < count; i++) {
           n3 = n1 + n2; 
           System.out.print(" " + n3);
           n1 = n2; 
           n2 = n3;
	}
       
   }
}
           