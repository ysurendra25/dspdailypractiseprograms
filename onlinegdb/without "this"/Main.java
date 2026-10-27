

//without using "this"
class Student1 {
	int id;
	String name;
	int age;
	
	Student1(int id,String name,int age) {
		id = id;
		name = name;
		age = age;
	}
	void display() {
	System.out.println(id);
	System.out.println(name);
	System.out.println(age);
	}
}
public class Main{
	public static void main(String[] args) {
		Student1 s1 = new Student1(1,"ram",21);
		s1.display();
	}

}


