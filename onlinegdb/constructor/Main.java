class Student{
    int id;
    String name;
    int age;
    
    Student(int x,String y,int y) {                 //using constructor and it is by default public
        id = x;
        name = y;
        age = z;
    }    
    void display() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(age);
    }
}

class main {
    public static void main(String[] args) {
        Student s1 = new Student1(1,"suri",21);
        s1.display();
        Student s2 = new Student(2,"vijay",23);
        s1.display();
        Student s3 = new Student(3,"varun",22);
        s3.display();
    }
}