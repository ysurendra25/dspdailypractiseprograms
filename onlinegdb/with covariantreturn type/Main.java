class Parent {
    Parent disp() {
        System.out.println("inside parent");
        return this;
    }
}

class Child {
    Child disp() {
        System.out.println("inside child");
        Child c = new Child();
        return c;                    //you simply write 4th line instead of 11,12th line...
    }
}

public class Main
{
	public static void main(String[] args) {
	
	Child c = new Child();
	c.disp();
		
	}
}
