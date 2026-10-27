//passing values in methods(5th line) and using return function


class Student{
    int disp(int age) {
        int x = age/10;
        return x;
    }
}


public class Main
{
	public static void main(String[] args) {
	    Student s1 = new Student();
	    int result = s1.disp(100);
	    System.out.println(result);
		
	}
}


//passing values in methos but not using return.

class Student{
    void disp(int age) {
        int x = age/10;
        System.out.println(x);
    }
}


public class Main
{
	public static void main(String[] args) {
	    Student s1 = new Student();
	    s1.disp(100);
		
	}
}
