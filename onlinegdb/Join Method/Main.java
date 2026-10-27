package ComparatorInterface;

class FirstP implements Runnable {
	public void run() {
		System.out.println("code is running");
	}
}
class SecondP implements Runnable {
	public void run() {
		for(int i=0;i<5;i++) {
			System.out.println(i);
			try {
				Thread.sleep(2000);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
}

class ThirdP implements Runnable {
	public void run() {
		for(int i=0;i<6;i++) {
			System.out.println("JIMMY");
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
    	 Thread t1 = new Thread(new FirstP());
    	 Thread t2 = new Thread(new SecondP());
    	 Thread t3 = new Thread(new ThirdP());
    	 Thread t4 = new Thread(new FirstP());
    	 
    	
    	 t1.start();
    	 t2.start();
    	 t3.start();
    	 t4.start();
    	 
    	 try {
			t1.join();
			t2.join();
			t3.join();
			t4.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
    	 
    	 
     }
}
