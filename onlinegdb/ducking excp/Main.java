package in1;
import java.util.*;

public class SamplePgm2 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	try {
		divide();
	} catch (Exception e) {
		System.out.println("handled at main");
	}
	}
	public static void divide() throws Exception{
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number:");
		int a = sc.nextInt();
		System.out.println("enter another number:");
		int b = sc.nextInt();
		int res = a/b;
		System.out.println(res);
		System.out.println("Ended");
		
	}
}
