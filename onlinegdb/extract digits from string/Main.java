package Collection;
import java.util.*;
public class Practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s1 = sc.nextLine();
        
        char c1[] = s1.toCharArray();
        
        for(int i=0;i<=c1.length-1;i++) {
        	if(c1[i]>='0' && c1[i]<='9') {
        		System.out.println(c1[i]);
        	} else {
        		continue;
        	}
        }
        
        
        
        
    }
}