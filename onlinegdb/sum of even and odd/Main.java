
import java.util.*;

public class Main {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int a1[] = new int[n];
	
	for(int i=0;i<=a1.length-1;i++) {
		a1[i] = sc.nextInt();
	}
	int esum = 0;
	int osum = 0;
	
	for(int i=0;i<=a1.length-1;i++) {
		if(a1[i]%2==0) {
			esum = esum + a1[i];
		} else {
			osum = osum + a1[i];
		}
	}
	System.out.println("sum of even: " + esum);
	System.out.println("Sum of odd: " + osum);
	
	
	}
}