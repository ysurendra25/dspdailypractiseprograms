//this type output comes if you use inheritance with constructor see 9th line if you remove extends parent means normal output comes

class Parent {
    Parent() {
        System.out.println("inside parent constructor");
    }
}
 
class Child extends Parent{                       
    Child() {
        System.out.println("Inside child constructor");
    }
}


public class Main
{
	public static void main(String[] args) {
		Child c = new Child();
	}
}
