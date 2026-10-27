
import java.util.*;

public class Main {

	public static void main(String[] args) {
		divide();
	}
	static void divide() {
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter a number");
			int a = sc.nextInt();
			System.out.println("Enter another number");
			int b = sc.nextInt();
			int res = a/b;
			System.out.println(res);
		} catch (Exception e) {
			System.out.println("Exception handled successfully");
		}
	}

}
