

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
	
	Vehicle v1 = new Car();  //upcasting
	Vehicle v2 = new Truck();
	
	    if(v1 instanceof Car) {
	        v1.disp11();
	        ((Car)(v1)).disp33();     //this is and 43line are child specialised methods in 34and35 lines we are in parent reference 
	    }                              //so we cant access directly thats why we used downcasting which is in 39and43 lines.....
	    if(v2 instanceof Truck) {
	    	v2.disp11();
	    	((Truck)(v2)).disp44();
	    }
}
}
