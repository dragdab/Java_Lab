import java.util.Scanner;
public class pattern1 {
   public static void main(String[] args) {
       
       int height = 3;
       for (int i = 1; i <= height; i++) {
           for (int j = 1 ; j <= i; j++) {
               System.out.print("* ");
           }
	   
           System.out.println();
	   for(int k = 0;k< 1;k++){
		System.out.print("* ");
	   }
	   
       }
	
   }
}