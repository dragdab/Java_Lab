import java.util.Scanner;
public class Sum{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);

		int a;
		int b;
		int sum;
		double avg;
		
		//Ask the user to input two numbers
		System.out.print("Enter two numbers: ");

		//getting input
		a = sc.nextInt();
		b = sc.nextInt();

		sum = a+b;
		avg = (a+b)/2.0;

		//Print the result
		System.out.println("The sum of two given numbers are: "+sum);
		System.out.print("Their average = "+avg);

	
	}


}