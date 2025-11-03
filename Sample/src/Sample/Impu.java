package Sample;

public class Impu {
public static void main(String[]args) {
	Worker1 t1=new Worker1();
	Worker2 t2=new Worker2();
	Worker3 t3=new Worker3();
	t1.start();
	t2.start();
	t3.start();
}
}
