package Sample;

public class Worker1 extends Thread{
public void run() {
	for(int i=0;i<=5;i++) {
		System.out.println("Worker 1 running"+i);
	}
}
}
