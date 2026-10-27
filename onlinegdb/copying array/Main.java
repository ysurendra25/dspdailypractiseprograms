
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
	 
	
	int newA[] = new int[a.length];
	for(int i=0;i<=a.length-1;i++) {
		newA[i] = a[i];
	}
	System.out.println("copied elemets are: ");
	for(int i=0;i<=a.length-1;i++) {
		System.out.println(newA[i]);
	}
	
}
}