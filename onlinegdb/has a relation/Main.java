
class Os {
	Os() {
		System.out.println("os is running");
	}
	void disp1() {
		System.out.println("os is installed");
	}
}

class Charger {
	String name;
	Charger(String s) {
		name = s;
		System.out.println("Charger company: "+name);
	}
	void disp2() {
		System.out.println("it is a charger");
	}
}

class Mobile {
	Os o = new Os();
	Mobile() {
		System.out.println("mobile created with os installed");
	}
	void disp3(Charger c) {
		System.out.println("mobile connected with charger");
	}
}


public class Main {

	public static void main(String[] args) {
		Mobile m = new Mobile();
		//m = null;
		Charger c = new Charger("Hp");
		m.disp3(c);
		m.o.disp1();
		

	}

}
