

class Developer {
	void work() {
		System.out.println("dev disp1");
	}
	void project() {
		System.out.println("dv disp2");
	}
}
class Pythondeveloper extends Developer {
	void work() {
		System.out.println("pythondev disp1");
	}
	void project() {
		System.out.println("pythondv disp2");
	}
}
class Javadeveloper extends Developer {
	void work() {
		System.out.println("javadev disp1");
	}
	void project() {
		System.out.println("javadv disp2");
	}
}

class Main {

	public static void main(String[] args) {
	Developer dev;
    dev = new Pythondeveloper();
    dev.work();
    dev.project();
    dev = new Javadeveloper();
    dev.work();
    dev.project();
     
     
	}
}
