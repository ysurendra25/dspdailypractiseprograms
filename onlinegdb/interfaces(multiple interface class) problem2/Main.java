

interface Cal1 {
	void sum();
	void sub();
}
interface Cal2 extends Cal1 {
	void mul(int a, int b);
	void div(int a,int b);
}

class MyCal implements Cal1,Cal2 {
	public void sum() {
		System.out.println(11+22);
	}
	public void sub() {
		System.out.println(44-33);
	}
	public void mul(int a,int b) {
		System.out.println(a*b);
	}
	public void div(int a,int b) {
		
		System.out.println(a/b);
	}
}

public class Main {

	public static void main(String[] args) {
		
		MyCal c1 = new MyCal();
		c1.sum();
		c1.sub();
		c1.mul(5,2);
		c1.div(10,5);

	}

}
