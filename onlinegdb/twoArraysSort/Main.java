import java.util.*;
public class Main
{
	public static void main(String[] args) {
// 		int arr1[] = {1,3,5,7};
// 		int arr2[] = {2,4,6,8};
// 		int res[] = new int[arr1.length+arr2.length];
// 		int pos = 0;
// 		int left1 = 0;
// 		int left2 = 0;
		
// 		for(int i=0;i<arr1.length+arr2.length;i++) {
// 		    if(left1<arr1.length && (left2>arr2.length ||arr1[left1]<arr2[left2])) {
// 		        res[pos] = arr1[left1];
// 		        left1++;
// 		    } else {
// 		        res[pos] = arr2[left2];
// 		        left2++;
// 		    }
// 		    pos++;
// 		}
		
// 		for(int ss:res) {
// 		    System.out.println(ss);
// 		}
		
		int n = 5;
		if(n%2==0) n=n/2;
		if(n%2!=0) n=(n+1)/2;
		
		int m = 5;
		int res = (int)(Math.ceil((double)m/2));
		System.out.println(res);
		
		
	}
}
