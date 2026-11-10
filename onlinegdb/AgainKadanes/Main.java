import java.util.*;

public class Main
{
	public static void main(String[] args) {
		int arr1[] = {1,2,3,4,5};
		int maxSum = arr1[0];
		int currSum = arr1[0];
		for(int i=1;i<arr1.length;i++) {
		    currSum = currSum + arr1[i];
		    // sum = maxSum + arr1[i];
		    currSum = Math.max(currSum,arr1[i]);
		    maxSum = Math.max(maxSum,currSum);
		}
		System.out.println(maxSum);
	}
}
