package filesss;
import java.io.FileWriter;
public class Writefiles {
	public static void main(String[]args) {
		try {
			FileWriter obj=new FileWriter("C:\\Users\\hardh\\OneDrive\\Desktop\\Project\\sample.txt");
			obj.write("this is me  i hate java");
			obj.close();
			System.out.println("successfull");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
