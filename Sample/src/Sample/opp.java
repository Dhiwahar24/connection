package Sample;
import java.util.Stack;
public class opp {
public static void main(String[]args) {
	Stack <Integer>obj=new Stack<Integer>();
	obj.push(20);
	obj.push(30);
	obj.push(80);
	obj.push(70);
	obj.push(100);
	int count=0;
	while(!obj.isEmpty()) {
	count=count+obj.pop();
	}
	System.out.println(count);
}	
}

//package Sample;
//import java.util.Stack;
//public class opp {
//public static void main(String[]ards) {
//Stack <Integer>obj=new Stack<Integer>();
//	obj.push(20);
//	obj.push(30);
//	obj.push(80);
//	obj.push(70);
//	obj.push(100);
//	obj.pop();
//	System.out.println(obj);
//	System.out.println(obj.isEmpty());
//	System.out.println(obj.peek());
//}
//}

