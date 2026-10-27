//diff bw static and instance methods
//explaining why we use static

class car {
    static void kmtometers(int ind) {
        int x = ind*1000;
        System.out.println("coverting kmtometers: "+x);
    }
    void carmileage(int z) {
        System.out.println("showed the mileage"+z);
    }
}
//you can clearly observe that if oyur static means you can directly call that method shown in 16 and 17th LinkageError
//we can use static that if no change in calculation like in kmtometers value only changes but calculATION is same.
//but in void mileage differs each car so we creating every time a object as a car and passing names.


public class Main
{
	public static void main(String[] args) {
		car.kmtometers(11);
		car.kmtometers(10);
		
		car benz=new car();
		benz.carmileage(15);
		benz.kmtometers(15);
		
		car tata = new car();
		tata.carmileage(18);
		tata.kmtometers(18);
	}
}
