
import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first string");
		String s1 = sc.nextLine();
		System.out.println("enter second string");
		String s2 = sc.nextLine();
		
		char c1[] = s1.toCharArray();
		char c2[] = s2.toCharArray();
		
		Arrays.sort(c1);
		Arrays.sort(c2);
		
		String revc1 = new String(c1);
		String revc2 = new String(c2);
		
		if(revc1.equals(revc2)) {
			System.out.println("it is anagram");
		} else {
			System.out.println("it is not anagram");
		}
		
		
		
	}
}