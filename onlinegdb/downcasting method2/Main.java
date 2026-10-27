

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

class Truck extends Vehicle {
  void disp11() {
		System.out.println("car1 is moving");
	}
	void disp44() {
		System.out.println("car3 is moving");
	}
}

class Main {

	public static void main(String[] args) {
	
	Vehicle v1 = new Car();
    accessmethod(v1);
	Vehicle v2 = new Truck();
	accessmethod(v2);
	
	}
	public static void accessmethod(Vehicle v) {
	   
	    if(v instanceof Car) {
	        v.disp11();
	        v.disp22();
	        ((Car) v).disp33();
	    } 
	    if(v instanceof Truck) {
	    	v.disp11();
	    	v.disp22();
	    	((Truck) v).disp44();
	    }
	   
	}
}
