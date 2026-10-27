import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("enter a number");
	int num = scan.nextInt();
	int count=0;
	if(num<0) {
	    System.out.println("enter big number");
	} else {
	    for(int i=2;i<=num-1;i++) {
	        if(num%i==0) {
	            count++;
	        } else if(count==0) {
	            System.out.println(num+" is a prime number.");
	            break;
	        } else {
	            System.out.println(num+" is not a prime number.");
	            break;
	        }
	    }
	}
	}
}

//method2 just changing the for loop observe it.
import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	System.out.println("enter a number");
	int num = scan.nextInt();
	int count=0;
	if(num<0) {
	    System.out.println("enter big number");
	} else {
	    for(int i=2;i<=Math.sqrt(num);i++) {
	        if(num%i==0) {
	            count++;
	        } else if(count==0) {
	            System.out.println(num+" is a prime number.");
	            break;
	        } else {
	            System.out.println(num+" is not a prime number.");
	            break;
	        }
	    }
	}
	}
}
