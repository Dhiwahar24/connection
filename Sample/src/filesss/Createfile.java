package filesss;
import java.io.File;
public class Createfile {
public static void main(String[]args) {
	try {
	File obj=new File("C:\\Users\\hardh\\OneDrive\\Desktop\\Project\\sample.txt");
	if(obj.createNewFile()){
		System.out.println("file created");
	}else {
		System.out.println("file already exist");
	}
	}catch(Exception e) {
		System.out.println("error occurs");
	}
}
}