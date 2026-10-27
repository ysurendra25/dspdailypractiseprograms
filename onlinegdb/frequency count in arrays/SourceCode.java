package too;
import java.util.*;
public class IntStr {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter size: ");
		int n = sc.nextInt();
		
		int a[] = new int[n];
		
		boolean visited[] = new boolean[n];
		
		System.out.println("enter the elements: ");
		
		for(int i=0;i<=a.length-1;i++) {
			a[i] = sc.nextInt();
		}
		
		
		
		for(int i=0;i<=a.length-1;i++) {
			
			if(visited[i] == true) {
				continue;
			} else if(visited[i] == false) {
				int count = 1;
				for(int j =i + 1;j<=a.length-1;j++) {
					if(a[i] == a[j]) {
						count++;
						visited[j] = true;
					}
				}
				System.out.println(a[i] + "occurs: " + count);
			}
			
			
		}
		
		
		
		
		
	}

}
