class Student {
    int age;  //instance var
    String name;  //instance var
    void price(int price) {
       int discount = 10;  //local var
       int x = price/discount;  //local var
       System.out.println(x);
    }
}
//instace and local var both inside the class only but instance var inside the class but not int he method u can see 2nd 3rd line
//coming to local var are inside of the method u can see in 5th line that is inside of price method(4th line).
//note:in instance var if we not give it takes reference values for string 'null',for int '0' values as default output.
//note2:in local var we must define the values otherwise it shows error.

public class Main
{
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.age = 21;
		s1.name = "surendra";
		System.out.println(s1.age);
		System.out.println(s1.name);
		s1.price(500);
	}
}
