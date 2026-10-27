
import java.util.*;

class FirstP extends Thread{
	public void run() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number for addition:");
		int a = sc.nextInt();
		System.out.println("enter another number for addition:");
		int b = sc.nextInt();
		
		int res = a+b;
		System.out.println("Addition is: "+res);
		
	}
}
class SecondP extends Thread{
	public void run() {
		for(char ch='a';ch<'i';ch++) {
			System.out.println(ch);
		}
	}
}
class ThirdP extends Thread{
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println(i);
		}
	}
}


public class Main {
       public static void main(String[] args) {
    	   FirstP f1 = new FirstP();
    	   SecondP s1 = new SecondP();
    	   ThirdP t1 = new ThirdP();
    	   
    	   f1.start();
    	   s1.start();
    	   t1.start();
    	   
    	   
    	   
       }
}
