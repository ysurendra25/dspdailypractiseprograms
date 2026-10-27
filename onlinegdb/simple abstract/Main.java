

abstract class Parenth {
	abstract void disp();
}

class Child0 extends Parenth {
	public void disp() {
		int side = 5;
		System.out.println(side*side);
	}
}


public class Main {

	public static void main(String[] args) {
		
		Parenth p = new Child0();
		p.disp();

	}

}
