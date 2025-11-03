package Sample;

public class Son extends Father {
	
	public void edu() {
		System.out.println("ece");
	}
	public static void main(String[]args) {
		Son obj=new Son();
		obj.edu();
		obj.vechicle();
		obj.bussiness();
		obj.property();
	}
}
