package Sample;
import java.util.HashSet;
import java.util.Stack;
public class Five {
public static void main(String[]args) {
	HashSet<String> obj=new HashSet<String>();
	obj.add("pink");
	obj.add("yellow");
	obj.add("red");
	obj.add("black");
	obj.add("green");
	obj.remove("red");
	System.out.println(obj);
	System.out.println(obj.size());
	System.out.println(obj.contains("green"));
	System.out.println(obj.isEmpty());
	
}
}
