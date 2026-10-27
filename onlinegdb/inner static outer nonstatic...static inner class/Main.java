

class Pgm1 {
	int a = 10;
	
	static class Pgm2 {
		static int b = 20;
		static void disp1() {
			System.out.println(b);
			Pgm1 p1 = new Pgm1();
		    System.out.println(p1.a);
		}
	}
	
	void disp2() {
		System.out.println(a);
		//if you want access inner class var,methods
		System.out.println(Pgm2.b);
		Pgm2.disp1();
	}
}



public class Main {

	public static void main(String[] args) {
		
		Pgm1 p11 = new Pgm1();
		p11.disp2();
		//if you want to access static inner class var,methods
		Pgm1.Pgm2.disp1();
		System.out.println(Pgm1.Pgm2.b);
		

	}

}
