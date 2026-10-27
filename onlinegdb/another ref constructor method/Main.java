class Student {
    int id;
    String name;
     
    Student(int x, String y) {
        id = x;
        name = y;
    }
    Student(Student ref) {
        id = ref.id;
        name = ref.name;
    }
    
    void disp() {
        System.out.println(id);
        System.out.println(name);
    }
}
class Main{
    public static void main(String[] args) {
        Student s1 = new Student(1,"ram");
        s1.disp();
        Student s2 = new Student(s1);
        s2.disp();
        
    }
}