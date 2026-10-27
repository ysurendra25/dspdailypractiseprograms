

class Vehicle {
	void disp11() {
		System.out.println("Vehicle1 is moving");
	}
	void disp22() {
		System.out.println("Vehicle2 is moving");
	}
}

class Car extends Vehicle {
	void disp11() {
		System.out.println("car1 is moving");
	}
	void disp33() {
		System.out.println("car3 is moving");
	}
}


public class Main {

	public static void main(String[] args) {
		Vehicle p = new Car();
		p.disp11();
		p.disp22();
		//p.disp33();      //here is the problem you cant access child specialised method while upcasting...
	}
}
