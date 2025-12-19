import java.util.Scanner;


    // Method to print stars horizontal
       

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of stars: ");
       
            int n = scanner.nextInt();

            

          for (int i = 0; i < n; i++) {
            System.out.print("* ");
          }
          System.out.println(); 

        for (int i = 0; i < n; i++) {
            System.out.println("*");

	}
}