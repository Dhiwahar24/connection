package filesss;

import java.io.File;
import java.util.Scanner;

public class Readfile {
	public static void main(String[]args) {
		try {
			File obj=new File("C:\\Users\\hardh\\OneDrive\\Desktop\\Project\\sample.txt");
			Scanner myobj=new Scanner(obj);
			if(myobj.hasNext()) {
				String value=myobj.nextLine();
				System.out.println(value);
			}
		}catch(Exception e) {
			System.out.println("error occured");
		}
	}

}
