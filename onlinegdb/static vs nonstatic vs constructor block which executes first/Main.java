class Student {
    Student() {
        System.out.println("Inside constructor method");
    }
    {
        System.out.println("Inside non-static block");
    }
    static{
        System.out.println("Inside static block");
    }
}


public class Main
{
	public static void main(String[] args) {
		Student s1 = new Student();
	}
}
