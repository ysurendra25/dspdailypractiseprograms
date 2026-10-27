package ComparatorInterface;

class Developer implements Runnable{
	
	public synchronized void run() {
		try {
			String ThreadName = Thread.currentThread().getName();
			System.out.println(ThreadName+" started using sources");
			Thread.sleep(3000);
			System.out.println(ThreadName+" still using resource");                                                       
			Thread.sleep(3000);
			System.out.println(ThreadName+" ended using resource");
			Thread.sleep(3000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}



public class SynPgmmain {

	public static void main(String[] args) {
		Developer dev = new Developer();
		
		Thread t1 = new Thread(dev);
		Thread t2 = new Thread(dev);
		Thread t3 = new Thread(dev);
		
		t1.setName("cdeveloper");
		t2.setName("pythondeveloper");
		t3.setName("javadeveloper");
		
		t1.start();
		t2.start();
		t3.start();
		

	}

}
