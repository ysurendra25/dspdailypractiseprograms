//without covariant return type

class Parent2 {
	Parent2 disp() {
		System.out.println("inside parent");
		return this;                         //this line you can change "return new Parent();" everything is same.you get same output..
	}                                         //or you can create object and return it...
}                                             //ex: Parent p = new Parent();
class Child2 extends Parent2 {                 //   return p;
	Parent2 disp() {
		System.out.println("inside child");
		super.disp();
		return new Parent2();               //this line you must specify like these because in 10th line you are using Parent2 disp() method which is present in Parent...
	}
}

class Main {
	public static void main(String[] args) {
		Child2 c = new Child2();
		Parent2 p = c.disp();  //upcasting
		
	}
}

//here in disp method we used parent only and you se  13th line we giving parent reference only
//also we need upcasting to print "inside child".
//for calling "inside parent" we need super(12th line) keyword.