

//using "this"
class Student {
	int id;
	String name;
	int age;
	
	Student(int id,String name,int age) {
		this.id = id;
		this.name = name;
		this.age = age;
	}
	void display() {
	System.out.println(id);
	System.out.println(name);
	System.out.println(age);
	}
}
public class Main {
	public static void main(String[] args) {
		Student s1 = new Student(1,"ram",21);
		s1.display();
	}

}
