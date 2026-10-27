//every time we dont want type all the information by using inheritance and using some methods 
//like super we can reuse and reduce our time.

class Vehicle {
	String model;
	String name;
	int year;
	
	Vehicle(String model,String name,int year) {
		this.model = model;
		this.name = name;
		this.year = year;
	}
	void display() {
		System.out.println("Car Name: " + name);
		System.out.println("Car Model: " + model);
		System.out.println("made in Year: " + year);
	}
	
}
//vehcle is car
class Car1 extends Vehicle{
	int seatingCapacity;
	Car1(String model,String name,int year,int seatingCapacity) {
		super(model,name,year);
		this.seatingCapacity = seatingCapacity;
	}
	
	void display() {
		super.display();
		System.out.println("Seating capacity is: " + seatingCapacity);
	}
}
//another class now vehicle is truck
class Truck1 extends Vehicle{
	int loadCapacity;
	Truck1(String model,String name,int year,int loadCapacity) {
		super(model,name,year);
		this.loadCapacity = loadCapacity;
	}
	
	void display() {
		super.display();
		System.out.println("Load Capacity: " + loadCapacity+" tons");
	}
}

public class Main {

	public static void main(String[] args) {
		Car1 c = new Car1("nano","TATA",2020,4);
		c.display();
		System.out.println();
        Truck1 t= new Truck1("tractor","John",2025,2);
        t.display();
	}

}
