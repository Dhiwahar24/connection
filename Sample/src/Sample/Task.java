package Sample;
import java.util.Scanner;
public class Task {
public static void main(String[]args) {
	 Scanner sc = new Scanner(System.in);
	
	 try {
		 System.out.print(" age: ");
		 int age = sc.nextInt();
		 System.out.println("ur age"+age);
	 }catch(Exception e) {
		 System.out.println("enter in number not in word.");
	 } 

}
}
