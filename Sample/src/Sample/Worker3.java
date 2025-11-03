package Sample;

public class Worker3 extends Thread{
	public void run() {
		for(int i=0;i<=5;i++) {
			System.out.println("Worker 3 running"+i);
		}
}
}
