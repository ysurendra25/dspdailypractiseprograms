class Parent {
    void disp() {
        System.out.println("inside parent method");
    }
}
class Son extends Parent {
    void disp2() {
        System.out.println("inside child method");
    }
}


public class Main
{
	public static void main(String[] args) {
		Son s1 = new Son();
		s1.disp();
		s1.disp2();
	}
}
