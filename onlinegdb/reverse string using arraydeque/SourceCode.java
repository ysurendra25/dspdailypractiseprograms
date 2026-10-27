package Practiseall;
import java.util.*;

public class PriorityPro {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String s1 = sc.nextLine();
		ArrayDeque a1 = new ArrayDeque();
		
		char c1[] = s1.toCharArray();
		
		for(Object xx:c1) {
			a1.add(xx);
		}
		StringBuilder sb = new StringBuilder();
		while(!a1.isEmpty()) {
			sb.append(a1.removeLast());
		}
		System.out.println(sb);
	    

	}

}
