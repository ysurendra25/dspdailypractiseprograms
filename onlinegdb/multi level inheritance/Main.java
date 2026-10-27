


class Person {
    String name;
    int age;
    void disp1() {
        System.out.println("Name is: "+name);
        System.out.println("person age is: "+age);
    }
}
class Student extends Person {
    int s_id;
    char grade;
    void disp2() {
        System.out.println("Studnt ID: "+s_id);
        System.out.println("Grade: "+grade);
    }
}
class GraduateStudent extends Student{
    String group;
    void disp3() {
    System.out.println("Group: " + group);
    }
}

class Main{
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name = "surendra";
        p1.age = 21;
        p1.disp1();
        Student s1 = new Student();
        s1.name = "varun";
        s1.age = 22;
        s1.s_id = 1234;
        s1.grade = 'A';
        s1.disp1();
        s1.disp2();
        GraduateStudent g1 = new GraduateStudent();
        g1.name="vijay";
        g1.age=23;
        g1.s_id=12345;
        g1.grade='A';
        g1.group="ECE";
        g1.disp1();
        g1.disp2();
        g1.disp3();
    }
}