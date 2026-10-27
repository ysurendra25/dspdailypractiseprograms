
import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		char c1[] = s1.toCharArray();
		
		char revc1[] = new char[c1.length];
		int j = revc1.length-1;
		for(int i=0;i<=c1.length-1;i++) {
				revc1[j]=c1[i];
				j--;	
		}
		String revstr = new String(revc1);
		System.out.println(revstr);
		//lets check if is palindrome or not
		if(s1.equals(revstr)) {
			System.out.println("it is palindrome");
		} else {
			System.out.println("it is not palindrome");
		}
	}

}
