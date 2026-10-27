/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		
		int arr1[] = {5,-3,5,1};
		
		int currSum = arr1[0];
		int maxSum = arr1[0];
		int minSum = arr1[0];
		int currSum2 = arr1[0];
		int totalSum = arr1[0];
		for(int i=1;i<arr1.length;i++) {
		    totalSum+=arr1[i];
		    currSum = Math.max(arr1[i],currSum+arr1[i]);
		    maxSum = Math.max(maxSum,currSum);
		    
		    currSum2 = Math.min(arr1[i],currSum2+arr1[i]);
		    minSum = Math.min(minSum,currSum2);
		}
		
		if(maxSum<0) {
		    System.out.println(maxSum);
		} else {
		    int circularSum = totalSum-minSum;
		    int answer = Math.max(circularSum,maxSum);
		    System.out.println(answer);
		}
		
	}
}
