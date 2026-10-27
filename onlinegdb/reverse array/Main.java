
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
	 
	int revA[] = new int[a.length];
	int j = revA.length-1;
	for(int i=0;i<=a.length-1;i++) {
		revA[j] = a[i];
		j--;
	}
	System.out.println("reverse array: ");
	for(int i =0;i<=a.length-1;i++) {
		System.out.println(revA[j]);
	}
	
	
}
}