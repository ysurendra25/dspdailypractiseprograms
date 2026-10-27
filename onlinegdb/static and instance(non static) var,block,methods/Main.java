class Student {
    int p;                    //2,3rd-instance or non static var
    int q;
    static int a;             //4,5th-static variables 
    static int b;
    
    static {
        System.out.println("Inside static block");              
        a=10;
        b=20;
    } 
    {
        System.out.println("inside non-static block");
        p=100;
        q=200;
    }
    static void disp1(){
        System.out.println("inside static method");
        System.out.println(a);
        System.out.println(b);
    } 
    void disp2(){
        System.out.println("Inside non-static method");
        System.out.println(p);
        System.out.println(q);
    }
    
}



public class Main
{
	public static void main(String[] args) {
	    Student.disp1();
	    
	     Student s1 = new Student();
	     s1.disp1();
	     s1.disp2();
	}
}
