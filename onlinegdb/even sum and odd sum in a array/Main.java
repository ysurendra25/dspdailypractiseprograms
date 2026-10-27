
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
	 int Esum = 0;
	 int Osum = 0;
	for(int i=0;i<=a.length-1;i++) {
		if(a[i]%2==0) {
			Esum = Esum + a[i];
		}  else {
			Osum = Osum + a[i];
		}
	}
	System.out.println("Even sum: " + Esum);
	System.out.println("odd sum: " + Osum);
}
}