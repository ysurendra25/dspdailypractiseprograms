

class Parent {
	int a = 10;
	void disp() {
		System.out.println("inside Parent dipslay");
		System.out.println("Parent a: " + a);
	}
}
class Child extends Parent {
	int a = 20;
	void disp() {
		System.out.println("Child a: " + a);
		//calling parent variable
		System.out.println("Parent a: " + super.a);
		//calling parent method.
		super.disp();
	}
}
public class Main {

	public static void main(String[] args) {
		Child c = new Child();
		c.disp();

	}

}
