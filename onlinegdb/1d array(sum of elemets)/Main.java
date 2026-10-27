
import java.util.*;
class Main {
public static void main(String[] args) {
	
	Scanner sc = new Scanner(System.in);
    System.out.println("enter size: ");
	int n = sc.nextInt();
	System.out.println("enter elements: ");
	
	int a[] = new int[n];
	for(int i=0;i<=a.length-1;i++) {
		a[i] = sc.nextInt();
	}
	System.out.println("your elements are: ");
	
	for(int i=0;i<=a.length-1;i++) {
		System.out.println(a[i]);
	}
	
	int sum=0;
	for(int i=0;i<=a.length-1;i++) {
		sum = sum + a[i];
	}
	System.out.println("sum of elements: " + sum);
	
}
}