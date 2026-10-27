//we can use anonymous inner class for interface class also....same like abstract class
//remember anonymousinner class mostly used for single method call but we can call multiple methods like below program



interface Program1 {
	void disp();
	void disp1();
	
}
public class Main {

	public static void main(String[] args) {
		Program1 p1 = new Program1(){
		public void disp() {
			System.out.println("inside disp");
		}
		public void disp1() {
			System.out.println("inside diap1");
		}
		};
        p1.disp();
        p1.disp1();
	}

}
