package Sample;
import java.util.Arrays;
public class Public {
public static void main(String[] args) {
int[][] arr1 = {{1, 2},{4, 3}};
int[][] arr2 = {{1, 3},{5, 3}};
int row=arr1.length;
int col=arr1[0].length;
int[][]out=new int[row][col];
for(int i=0;i<row;i++) {
	for(int j=0;j<col;j++) {
	 out[i][j]=arr1[i][j]+arr2[i][j];
	}
}
System.out.println(Arrays.deepToString(out));
}}




