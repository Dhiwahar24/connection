package filesss;
import java.io.File;
public class Deletefile {
public static void main(String[]args) {
	try {
		File obj=new File("C:\\Users\\hardh\\OneDrive\\Desktop\\Project\\sample.txt");
		obj.delete();
		System.out.println("file deleted");
	}catch(Exception e) {
		System.out.println("error occured");
	}
}
}
