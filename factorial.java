import java.util.Scanner;
public class factorial {
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
       int n;
       int fact = 1;
       System.out.print("Enter value of n");
	n = sc.nextInt();
       

       for (int i = 1; i <= n; i++) {
		fact = fact*i;
	}
       System.out.print("Factorial of" + n + "is" + fact);
   }
}
           