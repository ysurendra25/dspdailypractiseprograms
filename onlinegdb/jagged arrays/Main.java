
import java.util.*;
class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[][] = new int[3][];
		a[0] = new int[3];
		a[1] = new int[4];
		a[2] = new int[2];
		System.out.println("enter elements: ");
		
		for(int i=0;i<=a.length-1;i++) {
			for(int j=0;j<=a[i].length-1;j++) {
				a[i][j] = sc.nextInt();
			}
		}
		System.out.println("your elements are: ");
		for(int i=0;i<=a.length-1;i++) {
			for(int j=0;j<=a[i].length-1;j++) {
				System.out.print(a[i][j]);
			}
			System.out.println();
		}
		
	}
}