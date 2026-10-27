
import java.util.*;
class Main {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int a[][] = new int[3][3];
	System.out.println("enter elements: ");
	for(int i=0;i<=a.length-1;i++) {
		for(int j=0;j<=a[i].length-1;j++) {
			a[i][j] = sc.nextInt();
		}
	} 
	System.out.println("your elements are: ");
	for(int i=0;i<=a.length-1;i++) {
		for(int j=0;j<=a[i].length-1;j++) {
			System.out.print(a[i][j] + " ");
		}
		System.out.println();
	}
	int NewT[][] = new int[3][3];
	for(int i=0;i<=a.length-1;i++) {
		for(int j=0;j<=a[i].length-1;j++) {
			NewT[j][i] = a[i][j];
		}
	}
	System.out.println("Transpose matrix:");
	for(int i=0;i<=a.length-1;i++) {
		for(int j=0;j<=a[i].length-1;j++) {
			System.out.print(NewT[i][j] + " ");
		}
		System.out.println();
	}
	
}
}