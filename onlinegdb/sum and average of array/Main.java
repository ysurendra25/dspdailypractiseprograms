
import java.util.*;
class Main {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int a[] = new int[5];
	System.out.println("enter the elements: ");
	for(int i=0;i<=a.length-1;i++) {
		a[i] = sc.nextInt();
	}
	System.out.println("your elements: ");
	for(int i=0;i<=a.length-1;i++) {
		System.out.println(a[i]);
	}
	 int sum = 0;
	for(int i=0;i<=a.length-1;i++) {
		sum = sum + a[i];
	}
	System.out.println("sum: " + sum);
	System.out.println("avg: " + sum/5);  // 5 is size of array value.
	
}
}