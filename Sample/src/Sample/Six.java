package Sample;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Stack;
public class Six {
public static void main(String[]args) {
		LinkedHashSet<String> obj=new LinkedHashSet<String>();
		obj.add("pink");
		obj.add("yellow");
		obj.add("red");
		obj.add("black");
		obj.add("green");
	    obj.addFirst("black");
	    obj.addLast("blue");
		obj.remove("red");
		System.out.println(obj);
		System.out.println(obj.size());
		System.out.println(obj.contains("green"));
		System.out.println(obj.isEmpty());
}
}