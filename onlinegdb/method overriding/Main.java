class Parent {
   void display1() {
       System.out.println("indside Parent display1");
   } 
   void display2() {
       System.out.println("inside Parent display2");
   }
}

class Child extends Parent {
    
    @Override                              //we indicating it is overridden its our wish we can give or not
    void display2() {                         //this id overridden method
        System.out.println("inside Child display2");
    }
    void display3() {                         //this is child specific method.
        System.out.println("inside Child display3");
    }
}
//also display1() method automatically inherits from parent and prints the input in parent class.
public class Main
{
	public static void main(String[] args) {
		Parent p = new Parent();
		p.display1();
		p.display2();
		
		Child c = new Child();
		c.display1();
		c.display2();
		c.display3();
	}
}
