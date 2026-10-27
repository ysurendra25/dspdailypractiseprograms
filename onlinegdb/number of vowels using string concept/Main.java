
import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	  String s1 = sc.nextLine();
	  char c1[] = s1.toCharArray();
	  
	  int count = 0;
	  for(int i=0;i<=c1.length-1;i++) {
		  if(c1[i]=='a'||c1[i]=='e'||c1[i]=='i'||c1[i]=='o'||c1[i]=='u') {
			  count++;
		  }
	  }
	  System.out.println("no of vowels: " + count);
	  
	}
}