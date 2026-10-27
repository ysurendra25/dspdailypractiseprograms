
import java.util.*;

public class Practise1 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int a1[] = new int[n];
	
	for(int i=0;i<=a1.length-1;i++) {
		a1[i] = sc.nextInt();
	}
	int key = sc.nextInt();
	if(key>n) {
	key = key % n;
	}

	reverse(a1,0,key-1);
	reverse(a1,key,n-1);
	reverse(a1,0,n-1);
	
	for(int i=0;i<=a1.length-1;i++) {
		System.out.println(a1[i]);
	}
	}
	public static void reverse(int a1[],int start,int end) {
		while(start<end) {
			int temp;
			temp = a1[start];
			a1[start] = a1[end];
			a1[end] = temp;
			start++;
			end--;
			
			
		}
	}
}