
import java.util.Scanner; 
public class Main {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter array elements:");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		for(int i=0;i<=a.length-1;i++) {
			a[i]=sc.nextInt();
		}
		System.out.print("your elements: [");
		for(int i=0;i<=a.length-1;i++) {
			System.out.print(a[i]);
			if(i<a.length-1) {
				System.out.print(" ");
			}
		}
		System.out.print("]");
		
	}

}
