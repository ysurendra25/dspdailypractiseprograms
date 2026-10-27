class Student {
    int id;
    String name;
    
    Student() {
        this.id = id;
        this.name = name;
    }
    Student(int id,String name) {
        this.id = id;
        this.name = name;
    }
     Student(int x) {
        id = x;
    }
    void disp() {
        System.out.println(id);
        System.out.println(name);
    }
   
    
}


public class Main
{
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.disp();
		Student s2 = new Student(2,"ram");
		s2.disp();
		Student s3 = new Student(3);
		s3.disp();
	}
}
