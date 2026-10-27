
import java.util.Scanner; 
public class Main {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		
		System.out.println("enter elments: ");
		int a[] = new int[5];
		for(int i=0;i<=a.length-1;i++) {
			a[i]=sc.nextInt();
		}
		System.out.println("your elemets: ");
		for(int i=0;i<=a.length-1;i++) {
			System.out.println(a[i]);
		}
		
	}

}
