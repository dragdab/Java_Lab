import java.util.Scanner;
public class Compare{
	
	public static void main(String[] args){
		
		Scanner sc = new Scanner(System.in);
		int a;
		int b;
		int c;
	
		System.out.print("Enter values of a,b and c: ");

		a = sc.nextInt();
		b = sc.nextInt();
		c = sc.nextInt();

		if((a>b) && (a>c))
			System.out.print(a+"is the largest");
		else if((b>a) && (b>c))
			System.out.print(b+"is the largest");
		else
			System.out.print(c+"is the largest");
	}
}
