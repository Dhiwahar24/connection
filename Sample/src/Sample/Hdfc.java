package Sample;

public class Hdfc implements Banking {
	public void current() {
		System.out.println("current acc");
	}
	public void savings() {
		System.out.println("savings acc");
	}
	public static void main(String[] args) {
		Hdfc obj=new Hdfc();
		
		obj.current();
		obj.savings();
	}

}
