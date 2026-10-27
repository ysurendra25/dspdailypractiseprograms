
 class Pgm1 {
	static int a = 10;
	
	class Pgm2 {
		int b = 20;
		void disp1() {
			System.out.println(a);
			System.out.println(b);
		}
	}
	
	void disp2() {
		System.out.println(a);
		
		Pgm2 p2 = new Pgm2();
		p2.disp1();
		System.out.println(p2.b);
	}
}




public class Main{

	public static void main(String[] args) {
		
		Pgm1 p1 = new Pgm1();
		p1.disp2();
		System.out.println(p1.a);
		//if you want access inner class 
		Pgm1.Pgm2 p = p1.new Pgm2();
		System.out.println(p.b);
		p.disp1();
		
		

	}

}
