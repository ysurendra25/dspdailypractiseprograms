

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

public class Main {

	public static void main(String[] args) {
	Pythondeveloper pd = new Pythondeveloper();
	accessmethod(pd);
	Javadeveloper jd = new Javadeveloper();
	accessmethod(jd);	

	}                        //in place of accessmethod we write any word....
	public static void accessmethod(Developer jd) {
		jd.work();
		jd.project();
	}
}
