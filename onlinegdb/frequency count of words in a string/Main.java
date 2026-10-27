package Collection;
import java.util.*;
public class Practise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String s1 = sc.nextLine();
        
        char c1[] = s1.toCharArray();
        
        boolean visited[] = new boolean[c1.length];
        
        
        for(int i=0;i<=c1.length-1;i++) {
        	int count = 0;
        	if(visited[i]==true) {
        		continue;
        	} else {
        		for(int j=i;j<=c1.length-1;j++) {
        			if(c1[i]==c1[j]) {
        			count++;
        			visited[j]=true;
        			}
        			
        			
        		}
        		
        	}
        	System.out.println(c1[i] + ":" + count);
        	
        }
        
        
        
        
    }
}