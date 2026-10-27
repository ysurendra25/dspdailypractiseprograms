package ComparatorInterface;

import java.util.*;

class Hosp implements Runnable{
	String s1 = "bed";
	String s2 = "doctor";
	
	public void run() {
		String threadname = Thread.currentThread().getName();
		if(threadname.equals("tom")) {
			tomtreatment();
		} else {
			jerrytreatment();
		}		
	}
	
	void tomtreatment() {
		try {
			synchronized (s1) {
				System.out.println("tom occupied "+s1);
				Thread.sleep(2000);
				synchronized (s2) {
					System.out.println("tom occupied "+s2);
					Thread.sleep(2000);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	void jerrytreatment() {
		try {
			synchronized (s2) {
				System.out.println("jerry occupied "+s1);
				Thread.sleep(2000);
				synchronized (s1) {
					System.out.println("jerry occupied "+s2);
					Thread.sleep(2000);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
}




public class DeadLockPgm {

	public static void main(String[] args) {
		Hosp h1 = new Hosp();
		Thread t1 = new Thread(h1);
		Thread t2 = new Thread(h1);
		
		t1.setName("tom");
		t2.setName("jerry");
		
		t1.start();
		t2.start();
		
		

	}

}
