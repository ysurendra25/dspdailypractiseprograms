
import java.util.*;

public class Main {

	public static void main(String[] args) {
		
	  Scanner sc = new Scanner(System.in);
	  StringBuffer sb = new StringBuffer();
	  System.out.println(sb.capacity());
	  System.out.println(sb.length());
	  
	  sb.append("suri");
	  System.out.println(sb);
	  System.out.println(sb.capacity());
	  System.out.println(sb.length());
	  System.out.println(sb.reverse());
	  
	  sb.append(" is playing cricket since morning");
	  System.out.println(sb);
	  System.out.println(sb.capacity());
	  System.out.println(sb.length());
	  
	}
}