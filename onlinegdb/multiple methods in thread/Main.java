package ComparatorInterface;
import java.util.*;

class FirstP extends Thread {
	Scanner sc = new Scanner(System.in);
	public void run() {
		String threadName = Thread.currentThread().getName();
		
		if(threadName.equals("Addition")) {
			Addition();
		} else if(threadName.equals("Char")){
			PrintChar();
		} else {
			printWord();
		}
	}
	
	void Addition() {
		System.out.println("enter a number:");
		int a=sc.nextInt();
		System.out.println("enter another number:");
		int b = sc.nextInt();
		int res = a+b;
		System.out.println("Addition is: "+res);
	}
	void PrintChar() {
		for(char ch='a';ch<='i';ch++) {
			System.out.println(ch);
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	void printWord() {
		for(int i=0;i<5;i++) {
			System.out.println("KODNEST");
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}


public class RunnablePgm {
     public static void main(String[] args) {
    	 FirstP f1 = new FirstP();
    	 FirstP f2 = new FirstP();
    	 FirstP f3 = new FirstP();
    	 
    	 f1.setName("Addition");
    	 f2.setName("Char");
    	 f3.setName("Word");
    	 
    	 f1.start();
    	 f2.start();
    	 f3.start();
    	 
     }
}
