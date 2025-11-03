package Sample;
import java.util.Arrays;
public class Program {
public static void main(String[]args) {
	String n="welcome";
int vowels=0;
int nonvowels=0;
for(int i=0;i<n.length();i++) {
	char ch=n.charAt(i);
	if(ch=='a'||ch=='A'||ch=='e'||ch=='E'||ch=='i'||ch=='I'||ch=='o'||ch=='O'||ch=='u'||ch=='U') {
		vowels++;
	}else {
		nonvowels++;
	}
}
System.out.println(vowels);
System.out.println(nonvowels);

}}