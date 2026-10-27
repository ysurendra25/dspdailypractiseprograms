
import java.util.*;

public class Main{

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	try {
		divide();
	} catch (Exception e) {
		System.out.println("handled at main");
	}
	}
	public static void divide() {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter a number:");
			int a = sc.nextInt();
			System.out.println("Enter another number:");
			int b = sc.nextInt();
			int res = a/b;
			System.out.println(res);
		} 
		catch(Exception e) {
			System.out.println("Exception is handled at method");
			throw e;
		}
		
		finally {
			System.out.println("ended");
		}
		
	}
}
